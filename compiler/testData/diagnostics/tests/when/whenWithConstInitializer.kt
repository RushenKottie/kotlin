// FIR_IDENTICAL
// RUN_PIPELINE_TILL: FRONTEND

fun foo(): Int = 1

const val A = <!CONST_VAL_WITH_NON_CONST_INITIALIZER!>when (foo()) {
    1 -> 10
    else -> 20
}<!>

const val B = <!CONST_VAL_WITH_NON_CONST_INITIALIZER!>when {
    true -> 1
    else -> 2
}<!>


