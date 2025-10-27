// FIR_IDENTICAL
// RUN_PIPELINE_TILL: FRONTEND

enum class E1 { A, B }

enum class E2 { X, Y }

fun foo(x: E1) {
    <!NO_ELSE_IN_WHEN!>when<!> (x) {
        E1.A -> 1
        <!INCOMPATIBLE_ENUM_COMPARISON_ERROR!>E2.Y<!> -> 2
    }
}

