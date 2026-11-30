
package com.jdai.assistant

import android.app.Activity
import android.os.Bundle
import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.RecognitionListener
import android.speech.tts.TextToSpeech
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {

        private lateinit var output: TextView
            private lateinit var input: EditText
                private lateinit var tts: TextToSpeech
                    private var speechRecognizer: SpeechRecognizer? = null

                        override fun onCreate(savedInstanceState: Bundle?) {
                                    super.onCreate(savedInstanceState)

                                            tts = TextToSpeech(this, this)

                                                    val root = LinearLayout(this)
                                                            root.orientation = LinearLayout.VERTICAL
                                                                    root.setPadding(20, 30, 20, 20)
                                                                            root.setBackgroundColor(Color.rgb(8, 8, 12))

                                                                                    val title = TextView(this)
                                                                                            title.text = "✨ JD AI"
                                                                                                    title.textSize = 30f
                                                                                                            title.setTextColor(Color.CYAN)
                                                                                                                    title.gravity = Gravity.CENTER
                                                                                                                            root.addView(title)

                                                                                                                                    val greeting = TextView(this)
                                                                                                                                            greeting.text = "\nNamaskar Boss! Mu JD AI.\nKahantu, mu sunuchi."
                                                                                                                                                    greeting.textSize = 19f
                                                                                                                                                            greeting.setTextColor(Color.WHITE)
                                                                                                                                                                    root.addView(greeting)

                                                                                                                                                                            output = TextView(this)
                                                                                                                                                                                    output.text = "\nJD AI is ready."
                                                                                                                                                                                            output.textSize = 17f
                                                                                                                                                                                                    output.setTextColor(Color.GREEN)

                                                                                                                                                                                                            val scroll = ScrollView(this)
                                                                                                                                                                                                                    scroll.addView(output)
                                                                                                                                                                                                                            root.addView(scroll, LinearLayout.LayoutParams(
                                                                                                                                                                                                                                            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f
                                                                                                                                                                                                                            ))

                                                                                                                                                                                                                                    input = EditText(this)
                                                                                                                                                                                                                                            input.hint = "Type your message, Boss..."
                                                                                                                                                                                                                                                    input.setHintTextColor(Color.LTGRAY)
                                                                                                                                                                                                                                                            input.setTextColor(Color.WHITE)
                                                                                                                                                                                                                                                                    root.addView(input)

                                                                                                                                                                                                                                                                            val send = Button(this)
                                                                                                                                                                                                                                                                                    send.text = "SEND"
                                                                                                                                                                                                                                                                                            root.addView(send)

                                                                                                                                                                                                                                                                                                    send.setOnClickListener {
                                                                                                                                                                                                                                                                                                                    val message = input.text.toString().trim()
                                                                                                                                                                                                                                                                                                                                if (message.isNotEmpty()) {
                                                                                                                                                                                                                                                                                                                                                    reply(message)
                                                                                                                                                                                                                                                                                                                                                                    input.text.clear()
                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                    }

                                                                                                                                                                                                                                                                                                            val mic = Button(this)
                                                                                                                                                                                                                                                                                                                    mic.text = "🎤 SPEAK"
                                                                                                                                                                                                                                                                                                                            root.addView(mic)

                                                                                                                                                                                                                                                                                                                                    mic.setOnClickListener {
                                                                                                                                                                                                                                                                                                                                                    startVoice()
                                                                                                                                                                                                                                                                                                                                    }

                                                                                                                                                                                                                                                                                                                                            setContentView(root)
                        }

                            private fun reply(message: String) {
                                        val answer = "Namaskar Boss! Mu apananku sahajya karibi."
                                                output.append("\n\nBoss: $message\nJD: $answer")
                                                        tts.speak(answer, TextToSpeech.QUEUE_FLUSH, null, "jd_reply")
                            }

                                private fun startVoice() {
                                            if (checkSelfPermission(Manifest.permission.RECORD_AUDIO)
                                                        != PackageManager.PERMISSION_GRANTED) {
                                                                        requestPermissions(
                                                                                            arrayOf(Manifest.permission.RECORD_AUDIO), 101
                                                                        )
                                                                                    return
                                                        }

                                                                if (!SpeechRecognizer.isRecognitionAvailable(this)) {
                                                                                Toast.makeText(this, "Speech service unavailable", Toast.LENGTH_LONG).show()
                                                                                            return
                                                                }

                                                                        speechRecognizer?.destroy()
                                                                                speechRecognizer = SpeechRecognizer.createSpeechRecognizer(this)

                                                                                        speechRecognizer?.setRecognitionListener(object : RecognitionListener {
                                                                                                        override fun onReadyForSpeech(params: Bundle?) {}
                                                                                                                    override fun onBeginningOfSpeech() {}
                                                                                                                                override fun onRmsChanged(rmsdB: Float) {}
                                                                                                                                            override fun onBufferReceived(buffer: ByteArray?) {}
                                                                                                                                                        override fun onEndOfSpeech() {}
                                                                                                                                                                    override fun onEvent(eventType: Int, params: Bundle?) {}

                                                                                                                                                                                override fun onError(error: Int) {
                                                                                                                                                                                                    Toast.makeText(this@MainActivity, "Voice error: $error", Toast.LENGTH_SHORT).show()
                                                                                                                                                                                }

                                                                                                                                                                                            override fun onResults(results: Bundle?) {
                                                                                                                                                                                                                val words = results?.getStringArrayList(
                                                                                                                                                                                                                                        SpeechRecognizer.RESULTS_RECOGNITION
                                                                                                                                                                                                                )
                                                                                                                                                                                                                                val message = words?.firstOrNull()
                                                                                                                                                                                                                                                if (!message.isNullOrBlank()) {
                                                                                                                                                                                                                                                                        input.setText(message)
                                                                                                                                                                                                                                                                                            reply(message)
                                                                                                                                                                                                                                                                                                                input.text.clear()
                                                                                                                                                                                                                                                }
                                                                                                                                                                                            }

                                                                                                                                                                                                        override fun onPartialResults(partialResults: Bundle?) {}
                                                                                        })

                                                                                                val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
                                                                                                        intent.putExtra(
                                                                                                                        RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                                                                                                                                    RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
                                                                                                        )
                                                                                                                intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "or-IN")
                                                                                                                        intent.putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak to JD AI")

                                                                                                                                speechRecognizer?.startListening(intent)
                                }

                                    override fun onInit(status: Int) {
                                                if (status == TextToSpeech.SUCCESS) {
                                                                tts.language = Locale("or", "IN")
                                                }
                                    }

                                        override fun onDestroy() {
                                                    speechRecognizer?.destroy()
                                                            tts.stop()
                                                                    tts.shutdown()
                                                                            super.onDestroy()
                                        }
}

                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                            ))
                        }
}