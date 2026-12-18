package dev.tickstream.common.wire;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.nio.ByteOrder;

public final class Bytes {
    private static final VarHandle INT = MethodHandles.byteArrayViewVarHandle(int[].class, ByteOrder.LITTLE_ENDIAN);
    private static final VarHandle LONG = MethodHandles.byteArrayViewVarHandle(long[].class, ByteOrder.LITTLE_ENDIAN);

    private Bytes() {

    }

    public static void putInt(byte[] b, int offset, int value) {
        INT.set(b, offset, value);
    }

    public static void putLong(byte[] b, int offset, long value) {
        LONG.set(b, offset, value);
    }

    public static int getInt(byte[] b, int offset){
        return (int) INT.get(b, offset);
    }

    public static long getLong(byte[] b, int offset){
        return (long) LONG.get(b, offset);
    }
}
