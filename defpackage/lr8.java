package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.CodingErrorAction;
import org.msgpack.core.buffer.ArrayBufferInput;

/* loaded from: classes2.dex */
public abstract class lr8 {
    public static final Charset a = Charset.forName("UTF-8");
    public static final jr8 b;
    public static final kr8 c;

    static {
        jr8 jr8Var = new jr8();
        jr8Var.a = 512;
        jr8Var.b = 8192;
        jr8Var.c = 8192;
        jr8Var.o = true;
        b = jr8Var;
        kr8 kr8Var = new kr8();
        kr8Var.a = true;
        kr8Var.b = true;
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        kr8Var.c = codingErrorAction;
        kr8Var.o = codingErrorAction;
        kr8Var.X = Integer.MAX_VALUE;
        kr8Var.Y = 8192;
        kr8Var.Z = 8192;
        c = kr8Var;
    }

    public static ws8 a(byte[] bArr) {
        kr8 kr8Var = c;
        kr8Var.getClass();
        return new ws8(new ArrayBufferInput(bArr), kr8Var);
    }
}
