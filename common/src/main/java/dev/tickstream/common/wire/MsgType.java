package dev.tickstream.common.wire;

import dev.tickstream.common.ParseException;

public final class MsgType {
    public static final byte VERSION = 1;
    public static final byte SWAP = 10;
    public static final byte CURVE = 11;

    private MsgType() {

    }

    static void check(byte[] b, byte type, int length) {
        if (b==null || b.length!=length || b[0]!=type || b[1]!=VERSION)
            throw ParseException.INSTANCE;
    }

    // byyte[0] is type like SWAP/CURVE message type and byte[1] is message VERSION, if swap or curve message is updated then update in version
}
