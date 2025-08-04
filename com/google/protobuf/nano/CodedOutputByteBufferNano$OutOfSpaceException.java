package com.google.protobuf.nano;

import defpackage.rf0;
import java.io.IOException;

/* loaded from: classes.dex */
public class CodedOutputByteBufferNano$OutOfSpaceException extends IOException {
    public CodedOutputByteBufferNano$OutOfSpaceException(int i, int i2) {
        super(rf0.g("CodedOutputStream was writing to a flat byte array and ran out of space (pos ", i, " limit ", i2, ")."));
    }
}
