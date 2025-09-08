package eu.tutorials.a7minworkout

import android.app.Dialog
import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.os.CountDownTimer
import android.speech.tts.TextToSpeech
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import eu.tutorials.a7minworkout.FinishActivity
import eu.tutorials.a7minworkout.databinding.ActivityExerciseBinding
import eu.tutorials.a7minworkout.databinding.DialogCustomBackConfirmationBinding
import java.util.Locale

class ExerciseActivity : AppCompatActivity(), TextToSpeech.OnInitListener {
    private var binding : ActivityExerciseBinding? = null

    //variable for Timer which will initialized later
    private var restTimer: CountDownTimer? = null
    // The duration of the timer in milliseconds
    private var timerDuration: Long = 60000
    //pauseOffset = timerDuration - time left
    private var restprogress = 0
    private var restTimerDuration: Long = 1


    //when Exercise start
    //variable for Timer which will initialized later
    private var ExerciseTimer: CountDownTimer? = null
    // The duration of the timer in milliseconds
    private var ExerciseDuration: Long = 60000
    //pauseOffset = timerDuration - time left
    private var Exerciseprogress = 0
    private var exerciseTimerDuration: Long = 1


    //Exercises List
    private var exerciseList : ArrayList<ExerciseModel>? = null
    private var currentExercisePosition = -1

    //Text to Speech
    private var tts: TextToSpeech? = null

    private var player: MediaPlayer? = null


    //recycleView
    private var exerciseAdapter: ExerciseStatusAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityExerciseBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding?.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        setSupportActionBar(binding?.toolbarExercise)
        if (supportActionBar != null){
            supportActionBar?.setDisplayHomeAsUpEnabled(true)
        }

        exerciseList = Constants.defaultExerciseList()


        tts = TextToSpeech(
            this,
            this
        )

        binding?.toolbarExercise?.setNavigationOnClickListener {
customDialogForBackButton()        }

            setupRestview()

        setupExerciseStatusRecyclerView()
    }

   private fun customDialogForBackButton(){
        val customDialog = Dialog(this)
       val dialogBinding = DialogCustomBackConfirmationBinding.inflate((layoutInflater))
       customDialog.setContentView(dialogBinding.root)
       customDialog.setCanceledOnTouchOutside(false)
       dialogBinding.btnYes.setOnClickListener {

           this@ExerciseActivity.finish()
           customDialog.dismiss()
       }
       dialogBinding.btnNo.setOnClickListener {
           customDialog.dismiss()
       }

       customDialog.show()
    }



    private fun setupExerciseStatusRecyclerView(){
        binding?.rvExerciseStatus?.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL,false)

        exerciseAdapter = ExerciseStatusAdapter(exerciseList!!)
        binding?.rvExerciseStatus?.adapter = exerciseAdapter
    }


    private fun setupRestview(){

        try {
            val soundURI = Uri.parse("android.resource://eu.tutorials.a7minworkout/"+ R.raw.tada)
            player = MediaPlayer.create(applicationContext, soundURI)
            player?.isLooping = false
            player?.start()
        }catch (e: Exception){
            e.printStackTrace()
        }
        binding?.flRestView?.visibility = View.VISIBLE
        binding?.tvTitle?.visibility = View.VISIBLE
        binding?.tvExerciseName?.visibility = View.INVISIBLE
        binding?.flExerciseView?.visibility = View.INVISIBLE
        binding?.ivImage?.visibility = View.INVISIBLE
        binding?.tvUpcomingLabel?.visibility = View.VISIBLE
        binding?.tvUpComingExerciseName?.visibility = View.VISIBLE

        if (restTimer != null){
            restTimer?.cancel()
            restprogress = 0
        }
        binding?.tvUpComingExerciseName?.text = exerciseList!![currentExercisePosition+1].getName()
        setRestProgressBar()

    }

    private fun setupExerciseView(){
        binding?.flRestView?.visibility = View.INVISIBLE
        binding?.tvTitle?.visibility = View.INVISIBLE
        binding?.tvExerciseName?.visibility = View.VISIBLE
        binding?.flExerciseView?.visibility = View.VISIBLE
        binding?.ivImage?.visibility = View.VISIBLE
        binding?.tvUpcomingLabel?.visibility = View.INVISIBLE
        binding?.tvUpComingExerciseName?.visibility = View.INVISIBLE


        if(ExerciseTimer != null){
            ExerciseTimer?.cancel()
            Exerciseprogress = 0
        }

        speakOut(exerciseList!![currentExercisePosition].getName())

        binding?.ivImage?.setImageResource(exerciseList!![currentExercisePosition].getImage())
        binding?.tvExerciseName?.text = exerciseList!![currentExercisePosition].getName()

        setExerciseProgressBar()
    }

    private fun setRestProgressBar(){
        binding?.progressBar?.progress = restprogress

        restTimer = object : CountDownTimer(exerciseTimerDuration*10000,1000){
            override fun onTick(p0: Long) {
                restprogress++
                binding?.progressBar?.progress = 10 - restprogress
                binding?.tvTimer?.text = (10 - restprogress).toString()
            }

            override fun onFinish() {
                Toast.makeText(this@ExerciseActivity,
                    "Here now we will start the exercise!",
                    Toast.LENGTH_SHORT).show()
                currentExercisePosition++

                exerciseList!![currentExercisePosition].setIsSelected(true)
                exerciseAdapter!!.notifyDataSetChanged()

                setupExerciseView()

            }

        }.start()
    }


        //When Exercise starts
    private fun setExerciseProgressBar(){
        binding?.progressBar?.progress = restprogress

        ExerciseTimer = object : CountDownTimer(restTimerDuration*30000,1000){
            override fun onTick(p0: Long) {
                Exerciseprogress++
                binding?.progressBarExercise?.progress = 30 - Exerciseprogress
                binding?.tvTimerExercise?.text = (30 - Exerciseprogress).toString()
            }

            override fun onFinish() {



               if(currentExercisePosition < exerciseList?.size!! - 1){

                   exerciseList!![currentExercisePosition].setIsSelected(false)
                   exerciseList!![currentExercisePosition].setIsCompleted(true)
                   exerciseAdapter?.notifyDataSetChanged()
                   setupRestview()
               }else{
                   finish()
                   val intent = Intent(this@ExerciseActivity, FinishActivity::class.java)
                   startActivity(intent)

               }

            }

        }.start()
    }


    override fun onDestroy() {
        super.onDestroy()

        if (restTimer != null){
            restTimer?.cancel()
            restprogress = 0
        }

        if(ExerciseTimer != null){
            ExerciseTimer?.cancel()
            Exerciseprogress = 0
        }
        //Shutting down the Text to speech feature when activity is destroyed
        //START
        if(tts != null){
            tts!!.stop()
            tts!!.shutdown()
        }

        if (player != null){
            player!!.stop()
        }


        binding = null
    }

    override fun onInit(status: Int) {
        if(status == TextToSpeech.SUCCESS){
            //set US English as for tts
            val result = tts?.setLanguage(Locale.US)

            if(result == TextToSpeech.LANG_MISSING_DATA ||
                result == TextToSpeech.LANG_NOT_SUPPORTED){
                Log.e("TTS","The Language specified is not supported! ")
            }

        }else{
            Log.e("TTS","Initialization Failed")
        }
    }
    private fun speakOut(text: String){
        tts!!.speak(text, TextToSpeech.QUEUE_FLUSH, null,"")
    }


}