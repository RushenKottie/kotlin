// FIR_IDENTICAL
// RUN_PIPELINE_TILL: FRONTEND
// LANGUAGE: +VariableDeclarationInWhenSubject
// DIAGNOSTICS: -USELESS_IS_CHECK

fun test1() {
    when(val x = "hi") {
        "woof" -> x<!UNNECESSARY_SAFE_CALL!>?.<!>length
        else -> {}
    }
}

fun test2(x: String?) {
    when(val y: String <!INITIALIZER_TYPE_MISMATCH!>=<!> x) {
        is String -> x
    }
}

fun test3(x: Any?) {
    when(val y: Any  = x?: "") {
        is String -> y
        else -> {} 
    }
} 

fun test4(x: String? = null) {
    when(x!!.length) {
        18 -> 1
        else -> 0
    }
}
