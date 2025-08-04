package defpackage;

import android.net.Uri;
import android.view.View;
import java.util.BitSet;

/* loaded from: classes.dex */
public final class w75 extends chd {
    @Override // defpackage.chd
    public final void B(pg7 pg7Var, Object obj) {
        y75 y75Var = (y75) pg7Var;
        x75 x75Var = obj instanceof x75 ? (x75) obj : null;
        if (x75Var != null) {
            BitSet bitSet = (BitSet) x75Var.b;
            boolean z = bitSet.get(0);
            View view = this.a;
            if (z || bitSet.get(5)) {
                Uri uri = y75Var.b;
                if (uri == null) {
                    ((p32) view).d(y75Var.w0, Long.valueOf(y75Var.a));
                } else {
                    ((p32) view).setAvatar(uri);
                }
            }
            if (bitSet.get(1)) {
                ((p32) view).setOnline(y75Var.c);
            }
            if (bitSet.get(2)) {
                ((p32) view).setTitle(y75Var.X);
            }
            if (bitSet.get(3)) {
                ((p32) view).setSubtitle(y75Var.Y);
            }
            bitSet.get(4);
            if (bitSet.get(6)) {
                ((p32) view).setVerified(y75Var.o);
            }
        }
    }

    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void A(y75 y75Var) {
        p32 p32Var = (p32) this.a;
        long j = y75Var.a;
        p32Var.setId(j > 2147483647L ? Long.hashCode(j) : (int) j);
        p32Var.setTitle(y75Var.X);
        p32Var.setSubtitle(y75Var.Y);
        Uri uri = y75Var.b;
        if (uri == null) {
            p32Var.d(y75Var.w0, Long.valueOf(j));
        } else {
            p32Var.setAvatar(uri);
        }
        p32Var.setOnline(y75Var.c);
        p32Var.setVerified(y75Var.o);
    }
}
