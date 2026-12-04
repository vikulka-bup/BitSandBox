package com.example.bitsandbox

object BitLogic {
    fun bit(v: Int, i: Int) = (v shr i) and 1
    fun toggle(v: Int, i: Int) = v xor (1 shl i)
    fun hex(v: Int) = "0x" + v.toUInt().toString(16).uppercase().padStart(8, '0')
    fun bin(v: Int) = (31 downTo 0).joinToString("") { "${bit(v, it)}" }.chunked(8).joinToString(" ")
}