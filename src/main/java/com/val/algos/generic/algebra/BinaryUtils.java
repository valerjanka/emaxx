package com.val.algos.generic.algebra;

/**
 * @author valerjanka
 */
public class BinaryUtils {

    public static long binary(long number, long degree, LongBinaryStepAction action) {
        long result = action.zeroResult();
        while(degree > 0) {
            if((degree & 1) == 1) {
                result = action.operator(result, number);
            }
            number = action.nextNumber(number);
            degree >>= 1;
        }
        return result;
    }

    public static <T> T binary(T number, long degree, BinaryStepAction<T> action) {
        T result = action.zeroResult();
        while(degree > 0) {
            if((degree & 1) == 1) {
                result = action.operator(result, number);
            }
            number = action.nextNumber(number);
            degree >>= 1;
        }
        return result;
    }

    public interface BinaryStepAction<T> {
        T nextNumber(T number);
        T operator(T result, T number);
        T zeroResult();
    }

    public interface LongBinaryStepAction {
        long nextNumber(long number);
        long operator(long result, long number);
        long zeroResult();
    }

    /**
     * Creates Long pow action for binary calculations
     * @return long pow action
     */
    public static LongBinaryStepAction createLongPowAction() {
        return new LongBinaryStepAction() {
            @Override
            public long nextNumber(long number) {
                return number * number;
            }

            @Override
            public long operator(long result, long number) {
                return result * number;
            }

            @Override
            public long zeroResult() {
                return 1L;
            }
        };
    }

    /**
     * Create action for binary calculation of pow by mod
     * @param mod is mod
     * @return Long Pow Action by mod
     */
    public static LongBinaryStepAction createLongPowAction(final long mod) {
        return new LongBinaryStepAction() {
            @Override
            public long nextNumber(long number) {
                return (number * number) % mod;
            }

            @Override
            public long operator(long result, long number) {
                return (result * number) % mod;
            }

            @Override
            public long zeroResult() {
                return 1L;
            }
        };
    }


    /**
     * Create action for binary calculation of multiply by mod
     *
     * @param mod is mod
     * @return Long Pow Action by mod
     */
    public static LongBinaryStepAction createLongMultiplyAction(final long mod) {
        return new LongBinaryStepAction() {
            @Override
            public long nextNumber(long number) {
                return (number + number) % mod;
            }

            @Override
            public long operator(long result, long number) {
                return (result + number) % mod;
            }

            @Override
            public long zeroResult() {
                return 0L;
            }
        };
    }

}
