package defpackage;

import android.graphics.Typeface;
import java.nio.ByteBuffer;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes.dex */
public final class o39 {
    public final h39 a;
    public final char[] b;
    public final n39 c = new n39(LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY);
    public final Typeface d;

    public o39(Typeface typeface, h39 h39Var) {
        int i;
        int i2;
        this.d = typeface;
        this.a = h39Var;
        int iA = h39Var.a(6);
        if (iA != 0) {
            int i3 = iA + h39Var.a;
            i = ((ByteBuffer) h39Var.o).getInt(((ByteBuffer) h39Var.o).getInt(i3) + i3);
        } else {
            i = 0;
        }
        this.b = new char[i * 2];
        int iA2 = h39Var.a(6);
        if (iA2 != 0) {
            int i4 = iA2 + h39Var.a;
            i2 = ((ByteBuffer) h39Var.o).getInt(((ByteBuffer) h39Var.o).getInt(i4) + i4);
        } else {
            i2 = 0;
        }
        for (int i5 = 0; i5 < i2; i5++) {
            hte hteVar = new hte(this, i5);
            g39 g39VarC = hteVar.c();
            int iA3 = g39VarC.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) g39VarC.o).getInt(iA3 + g39VarC.a) : 0, this.b, i5 * 2);
            e07.j("invalid metadata codepoint length", hteVar.b() > 0);
            this.c.a(hteVar, 0, hteVar.b() - 1);
        }
    }
}
