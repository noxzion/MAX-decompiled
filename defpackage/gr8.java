package defpackage;

import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class gr8 {
    protected volatile int cachedSize = -1;

    public static final <T extends gr8> T mergeFrom(T t, byte[] bArr, int i, int i2) throws InvalidProtocolBufferNanoException {
        try {
            n13 n13Var = new n13(bArr, i, i2);
            t.mergeFrom(n13Var);
            n13Var.a(0);
            return t;
        } catch (InvalidProtocolBufferNanoException e) {
            throw e;
        } catch (IOException unused) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
        }
    }

    public static final boolean messageNanoEquals(gr8 gr8Var, gr8 gr8Var2) {
        int serializedSize;
        if (gr8Var == gr8Var2) {
            return true;
        }
        if (gr8Var == null || gr8Var2 == null || gr8Var.getClass() != gr8Var2.getClass() || gr8Var2.getSerializedSize() != (serializedSize = gr8Var.getSerializedSize())) {
            return false;
        }
        byte[] bArr = new byte[serializedSize];
        byte[] bArr2 = new byte[serializedSize];
        toByteArray(gr8Var, bArr, 0, serializedSize);
        toByteArray(gr8Var2, bArr2, 0, serializedSize);
        return Arrays.equals(bArr, bArr2);
    }

    public static final void toByteArray(gr8 gr8Var, byte[] bArr, int i, int i2) {
        try {
            o13 o13Var = new o13(bArr, i, i2);
            gr8Var.writeTo(o13Var);
            if (o13Var.a.remaining() == 0) {
            } else {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
        } catch (IOException e) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract int computeSerializedSize();

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getSerializedSize() {
        int iComputeSerializedSize = computeSerializedSize();
        this.cachedSize = iComputeSerializedSize;
        return iComputeSerializedSize;
    }

    public abstract gr8 mergeFrom(n13 n13Var);

    public String toString() throws SecurityException, IllegalArgumentException {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            xie.D(null, this, new StringBuffer(), stringBuffer);
            return stringBuffer.toString();
        } catch (IllegalAccessException e) {
            return "Error printing proto: " + e.getMessage();
        } catch (InvocationTargetException e2) {
            return "Error printing proto: " + e2.getMessage();
        }
    }

    public abstract void writeTo(o13 o13Var);

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public gr8 m3clone() throws CloneNotSupportedException {
        return (gr8) super.clone();
    }

    public static final <T extends gr8> T mergeFrom(T t, byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (T) mergeFrom(t, bArr, 0, bArr.length);
    }

    public static final byte[] toByteArray(gr8 gr8Var) {
        int serializedSize = gr8Var.getSerializedSize();
        byte[] bArr = new byte[serializedSize];
        toByteArray(gr8Var, bArr, 0, serializedSize);
        return bArr;
    }
}
