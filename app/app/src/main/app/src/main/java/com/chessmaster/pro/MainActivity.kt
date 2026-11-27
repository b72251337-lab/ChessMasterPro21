
package com.chessmaster.pro

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*
import android.graphics.Typeface

class MainActivity : Activity() {

    private val light = Color.rgb(238, 238, 210)
    private val dark = Color.rgb(118, 150, 86)

    private val pieces = arrayOf(
        arrayOf("♜","♞","♝","♛","♚","♝","♞","♜"),
        arrayOf("♟","♟","♟","♟","♟","♟","♟","♟"),
        arrayOf("","","","","","","",""),
        arrayOf("","","","","","","",""),
        arrayOf("","","","","","","",""),
        arrayOf("","","","","","","",""),
        arrayOf("♙","♙","♙","♙","♙","♙","♙","♙"),
        arrayOf("♖","♘","♗","♕","♔","♗","♘","♖")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun showHome() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(18, 24, 18, 18)
            setBackgroundColor(Color.rgb(20, 25, 35))
        }

        val title = TextView(this).apply {
            text = "CHESS MASTER PRO"
            textSize = 25f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "OFFLINE CHESS TRAINING"
            textSize = 12f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        root.addView(title)
        root.addView(subtitle)

        val status = TextView(this).apply {
            text = "White to move"
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 20, 0, 12)
        }

        root.addView(status)

        val board = GridLayout(this).apply {
            rowCount = 8
            columnCount = 8
        }

        for (r in 0..7) {
            for (c in 0..7) {
                val square = TextView(this).apply {
                    text = pieces[r][c]
                    textSize = 29f
                    gravity = Gravity.CENTER
                    setTextColor(Color.BLACK)
                    setBackgroundColor(
                        if ((r + c) % 2 == 0) light else dark
                    )
                    contentDescription = "Chess square ${r + 1}, ${c + 1}"
                    setOnClickListener {
                        status.text = "Selected square: ${'a' + c}${8 - r}"
                    }
                }

                val params = GridLayout.LayoutParams(
                    GridLayout.spec(r, 1f),
                    GridLayout.spec(c, 1f)
                ).apply {
                    width = 0
                    height = 0
                }

                board.addView(square, params)
            }
        }

        root.addView(
            board,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                340
            )
        )

        addButton(root, "OPENING LIBRARY") {
            showMessage("Opening library coming next!")
        }

        addButton(root, "TACTICS AND GAMBITS") {
            showMessage("Tactics training coming next!")
        }

        addButton(root, "STOCKFISH ANALYSIS") {
            showMessage("Engine integration coming next!")
        }

        addButton(root, "RESET BOARD") {
            showHome()
        }

        setContentView(root)
    }

    private fun addButton(
        parent: LinearLayout,
        label: String,
        action: () -> Unit
    ) {
        val button = Button(this).apply {
            text = label
            textSize = 13f
            setOnClickListener { action() }
        }

        parent.addView(
            button,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                52
            )
        )
    }

    private fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
