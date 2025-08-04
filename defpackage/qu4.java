package defpackage;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.TypedValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class qu4 implements nu4 {
    public final t97 a;
    public final t97 b;

    public qu4(t97 t97Var, t97 t97Var2) {
        this.a = t97Var;
        this.b = t97Var2;
    }

    @Override // defpackage.nu4
    public final boolean a(int i, CharSequence charSequence) {
        h().getClass();
        if (charSequence == null || charSequence.length() == 0 || i < 0 || i > h0e.V(charSequence)) {
            return false;
        }
        int iCodePointAt = charSequence.toString().codePointAt(i);
        return a24.R(iCodePointAt) || iCodePointAt == 8205 || iCodePointAt == 8419;
    }

    @Override // defpackage.nu4
    public final CharSequence b(int i, CharSequence charSequence) {
        Spannable spannableE = h().e(i, charSequence);
        return spannableE == null ? "" : spannableE;
    }

    @Override // defpackage.nu4
    public final List c(CharSequence charSequence) {
        List listD = h().d(charSequence);
        ArrayList arrayList = new ArrayList(q23.H(listD, 10));
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            arrayList.add((CharSequence) ((wia) it.next()).a);
        }
        return arrayList;
    }

    @Override // defpackage.nu4
    public final CharSequence d(long j, String str, String str2, CharSequence charSequence, int i) {
        Spanned spanned;
        CharSequence charSequenceB = b(i, charSequence);
        int length = charSequenceB.length();
        try {
            spanned = charSequenceB instanceof Spanned ? (Spanned) charSequenceB : null;
        } catch (Throwable unused) {
        }
        Object[] spans = spanned != null ? spanned.getSpans(0, length, yu4.class) : null;
        yu4[] yu4VarArr = (yu4[]) spans;
        yu4 yu4Var = yu4VarArr != null ? (yu4) cs.Y(yu4VarArr) : null;
        if (yu4Var == null || str == null) {
            return charSequenceB;
        }
        ji jiVar = (ji) this.b.getValue();
        jiVar.getClass();
        if (charSequence == null || charSequence.length() == 0) {
            return "";
        }
        zj zjVar = new zj(jiVar.b, i, hrd.a(new ese(Long.valueOf(j), str, str2 != null ? str2 : "")), new ki(yu4Var.Y), jiVar.a);
        zjVar.setBounds(0, 0, i, i);
        ak akVar = new ak(j, zjVar);
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(akVar, 0, charSequence.length(), 33);
        return spannableString;
    }

    @Override // defpackage.nu4
    public final CharSequence e(CharSequence charSequence) {
        wv4 wv4VarH = h();
        wv4VarH.c.getClass();
        Spannable spannableE = wv4VarH.e(a24.X(TypedValue.applyDimension(2, 20, dh4.c().getDisplayMetrics())), charSequence);
        return spannableE == null ? "" : spannableE;
    }

    @Override // defpackage.nu4
    public final List f(CharSequence charSequence) {
        return h().d(charSequence);
    }

    @Override // defpackage.nu4
    public final boolean g(CharSequence charSequence) {
        h().getClass();
        if (charSequence == null || charSequence.length() == 0) {
            return false;
        }
        return charSequence.codePoints().allMatch(new sf3(1));
    }

    public final wv4 h() {
        return (wv4) this.a.getValue();
    }
}
