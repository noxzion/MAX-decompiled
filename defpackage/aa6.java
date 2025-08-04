package defpackage;

import android.net.Uri;
import java.util.List;

/* loaded from: classes.dex */
public final class aa6 extends chd {
    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void A(z96 z96Var) {
        String string;
        kh3 kh3Var = (kh3) this.a;
        kh3Var.setId(Long.hashCode(z96Var.y0));
        q1b q1bVar = z96Var.c;
        boolean zM = kh3Var.M(q1bVar.a.toString());
        CharSequence charSequenceO = q1bVar.a;
        List list = z96Var.Z;
        if (zM) {
            charSequenceO = udd.O(charSequenceO, list, q1bVar.b);
        }
        kh3Var.setName(charSequenceO);
        q1b q1bVar2 = z96Var.o;
        boolean zL = kh3Var.L(q1bVar2.a.toString());
        CharSequence charSequenceO2 = q1bVar2.a;
        if (zL) {
            charSequenceO2 = udd.O(charSequenceO2, list, q1bVar2.b);
        }
        kh3Var.setMessage(charSequenceO2);
        Uri uri = z96Var.X;
        if (uri == null || (string = uri.toString()) == null) {
            string = Uri.EMPTY.toString();
        }
        kh3Var.O(z96Var.a, z96Var.b, string);
    }
}
