package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // C'est ici que l'application commence réellement
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // J'appelle ma fonction pour qu'elle s'exécute au lancement
        exercise01Variables()
        exercise02Conditions()
    }

    fun exercise01Variables() {
        println("=== Exercice 1 - Variables, types et affichage ---")

        val firstname: String = "Ryan"
        val name: String = "Sebbouh"
        val age: Int = 26
        val average: Int = 10
        val isActive: Boolean = true
        println("$firstname, $name")
        println("L'age: $age")
        println("La moyennne : $average")
        println("En activitée: $isActive")
    }
    fun exercise02Conditions() {
        println("=== Exercice 2 - Conditions ===")

        val grade = 14.0
        if(grade>=10){
            println("Validé")

        }
        else {
            println("Non validé")
        }
        val level= if(grade>=16){
            "Très bien"

            }
        else if (grade>=14){
            "Bien"
        }
        else if (grade>=12){
            "Assez bien"
        }
        else if(grade>=10){
            "Passable"
        }
        else{
            "insuffisant"
        }
        // TODO 3 : créer une variable level selon la note :
        // - note >= 16 : "Très bien"
        // - note >= 14 : "Bien"
        // - note >= 12 : "Assez bien"
        // - note >= 10 : "Passable"
        // - sinon : "Insuffisant"

        // TODO 4 : afficher le niveau.
    }
}