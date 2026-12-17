package com.luciano.escudocelular
import android.app.Activity
import android.os.Bundle
import android.widget.TextView
class MainActivity: Activity(){
 override fun onCreate(b:Bundle?){super.onCreate(b);setContentView(TextView(this).apply{text="Escudo Celular"})}
 fun verificar(p:Set<String>):Boolean{return p.intersect(setOf("sms","contatos","microfone","camera")).size>=2}
}
