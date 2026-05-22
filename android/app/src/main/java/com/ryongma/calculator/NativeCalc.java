package com.ryongma.calculator;

/**
 * JNI wrapper for libnativecalc.so.
 *
 * The package and class name must stay exactly com.ryongma.calculator.NativeCalc:
 * the native library exports its functions as
 *   Java_com_ryongma_calculator_NativeCalc_add
 *   Java_com_ryongma_calculator_NativeCalc_subtract
 * and JNI binds them by that fully-qualified name. Renaming or moving this class
 * would cause an UnsatisfiedLinkError at call time.
 *
 * NOTE: the operand/return types (double) were inferred to match the JAR's
 * MulDivCalculator API. If the native side actually uses int, adjust here.
 */
public class NativeCalc {
    static {
        // Loads libnativecalc.so from jniLibs/<abi>/.
        System.loadLibrary("nativecalc");
    }

    public static native double add(double a, double b);

    public static native double subtract(double a, double b);
}
