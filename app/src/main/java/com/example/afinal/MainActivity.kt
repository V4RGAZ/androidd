package com.example.afinal

import android.app.Activity
import android.app.FragmentTransaction
import android.os.Bundle
import android.view.View
import android.widget.CheckBox


class MainActivity : Activity() {

    private lateinit var frag1: Fragment1
    private lateinit var frag2: Fragment2
    private lateinit var chbStack: CheckBox

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        frag1 = Fragment1()
        frag2 = Fragment2()
        chbStack = findViewById(R.id.chbStack)

        val btnAdd = findViewById<View>(R.id.btnAdd)
        val btnRemove = findViewById<View>(R.id.btnRemove)
        val btnReplace = findViewById<View>(R.id.btnReplace)

        val listener = View.OnClickListener { v ->
            handleFragmentTransaction(v)
        }

        btnAdd.setOnClickListener(listener)
        btnRemove.setOnClickListener(listener)
        btnReplace.setOnClickListener(listener)
    }

    private fun handleFragmentTransaction(v: View) {
        val fTrans: FragmentTransaction = fragmentManager.beginTransaction()

        when (v.id) {
            R.id.btnAdd -> fTrans.add(R.id.frgmCont, frag1)
            R.id.btnRemove -> fTrans.remove(frag1)
            R.id.btnReplace -> fTrans.replace(R.id.frgmCont, frag2)
        }

        if (chbStack.isChecked) {
            fTrans.addToBackStack(null)
        }
        fTrans.commit()
    }

}