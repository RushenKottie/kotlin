// FIR_IDENTICAL
// RUN_PIPELINE_TILL: FRONTEND
// WITH_STDLIB
// ISSUE: KT-81915

import org.jetbrains.annotations.*

@Target(AnnotationTarget.EXPRESSION)
@Retention(AnnotationRetention.SOURCE)
annotation class ExpAnn


@Target(AnnotationTarget.LOCAL_VARIABLE)
@Retention(AnnotationRetention.SOURCE)
annotation class VarAnn

fun test(): Int? {
    when (@ExpAnn println()) { // the situation from issue was not reproduced
        Unit -> return 1
    }
}

fun test1(x: Int): Int? {
    return when(<!WRONG_ANNOTATION_TARGET!>@ExpAnn<!> val y = x/2) {
        2 -> x
        else -> null
    }
}

fun test2() {
    when(@VarAnn val y = 12) {
        1 -> 1
        else -> 0
    }
}

