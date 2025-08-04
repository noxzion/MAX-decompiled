package defpackage;

import android.net.Uri;
import android.view.View;
import java.util.BitSet;

/* loaded from: classes.dex */
public final class a85 extends chd {
    public u16 J0;
    public u16 K0;

    @Override // defpackage.chd
    public final void B(pg7 pg7Var, Object obj) {
        y75 y75Var = (y75) pg7Var;
        x75 x75Var = obj instanceof x75 ? (x75) obj : null;
        if (x75Var != null) {
            BitSet bitSet = (BitSet) x75Var.b;
            boolean z = bitSet.get(0);
            View view = this.a;
            if (z) {
                kh3 kh3Var = (kh3) view;
                Uri uri = y75Var.b;
                if (uri == null) {
                    uri = Uri.EMPTY;
                }
                kh3Var.O(y75Var.a, y75Var.w0, uri.toString());
            }
            if (bitSet.get(2)) {
                ((kh3) view).setName(y75Var.X);
            }
            boolean z2 = bitSet.get(3);
            CharSequence charSequence = y75Var.Y;
            if (z2) {
                ((kh3) view).setMessage(charSequence);
            }
            if (bitSet.get(4)) {
                kh3 kh3Var2 = (kh3) view;
                if (y75Var.Z) {
                    a24.Z(kh3Var2, 300L, new z75(this, y75Var, 2));
                    kh3Var2.setMessage(charSequence);
                    kh3Var2.N();
                } else {
                    a24.Z(kh3Var2, 300L, new z75(this, y75Var, 3));
                    if (charSequence == null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    kh3Var2.P(charSequence, new zu4(this, 5, y75Var));
                    kh3Var2.setMessage(null);
                }
            }
        }
    }

    @Override // defpackage.chd
    public final void D() {
        this.J0 = null;
        this.K0 = null;
    }

    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void A(y75 y75Var) {
        kh3 kh3Var = (kh3) this.a;
        long j = y75Var.a;
        kh3Var.setId((int) (j >> 32));
        if (y75Var.Z) {
            kh3Var.setMessage(y75Var.Y);
        } else {
            kh3Var.setMessage(null);
        }
        kh3Var.setName(y75Var.X);
        Uri uri = y75Var.b;
        if (uri == null) {
            uri = Uri.EMPTY;
        }
        kh3Var.O(j, y75Var.w0, uri.toString());
    }
}
