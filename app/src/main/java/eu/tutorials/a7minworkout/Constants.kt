package eu.tutorials.a7minworkout

object Constants {

    fun defaultExerciseList(): ArrayList<ExerciseModel>{
        val exerciseList = ArrayList<ExerciseModel>()
        val jumingJacks = ExerciseModel(
            1,
            "Jumping Jacks",
            R.drawable.jumpingjacks,
            false,
            false
        )
        exerciseList.add(jumingJacks)

        val dips = ExerciseModel(
            2,
            "Dips",
            R.drawable.dips,
            false,
            false
        )
        exerciseList.add(dips)

        val highKnees = ExerciseModel(
            3,
            "High Knees",
            R.drawable.highknees,
            false,
            false
        )
        exerciseList.add(highKnees)

        val lunges = ExerciseModel(
            4,
            "Lunges",
            R.drawable.lunges,
            false,
            false
        )
        exerciseList.add(lunges)

        val plank = ExerciseModel(
            5,
            "Plank",
            R.drawable.plank,
            false,
            false
        )
        exerciseList.add(plank)

        val pushupRotation = ExerciseModel(
            6,
            "Pushup Rotation",
            R.drawable.pushuprotation,
            false,
            false
        )
        exerciseList.add(pushupRotation)

        val pushUps = ExerciseModel(
            7,
            "PushUps",
            R.drawable.pushups,
            false,
            false
        )
        exerciseList.add(pushUps)

        val sidePlank = ExerciseModel(
            8,
            "Side Plank",
            R.drawable.sideplank,
            false,
            false
        )
        exerciseList.add(sidePlank)

        val squats = ExerciseModel(
            9,
            "Squats",
            R.drawable.squats,
            false,
            false
        )
        exerciseList.add(squats)
        val stepOnChair = ExerciseModel(
            10,
            "Step-On-Chair",
            R.drawable.steponchair,
            false,
            false
        )
        exerciseList.add(stepOnChair)

        val wallSit = ExerciseModel(
            11,
            "Wall Sit",
            R.drawable.wallsit,
            false,
            false
        )
        exerciseList.add(wallSit)

        val crunches = ExerciseModel(
            12,
            "Crunches",
            R.drawable.crunches,
            false,
            false
        )
        exerciseList.add(crunches)



                return exerciseList
    }
}