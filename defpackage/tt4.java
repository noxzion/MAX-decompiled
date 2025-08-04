package defpackage;

import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class tt4 implements nu4 {
    public final pt4 a;

    public tt4(pt4 pt4Var) {
        this.a = pt4Var;
    }

    @Override // defpackage.nu4
    public final boolean a(int i, CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && i >= 0 && i < charSequence.length()) {
            try {
                CharSequence charSequenceG = this.a.g(0, charSequence.length(), charSequence, Integer.MAX_VALUE, 1);
                if (charSequenceG instanceof Spanned) {
                    Spanned spanned = (Spanned) charSequenceG;
                    ite[] iteVarArr = (ite[]) spanned.getSpans(0, spanned.length(), ite.class);
                    if (iteVarArr != null && iteVarArr.length != 0) {
                        for (ite iteVar : iteVarArr) {
                            int spanStart = spanned.getSpanStart(iteVar);
                            int spanEnd = spanned.getSpanEnd(iteVar);
                            if (i >= spanStart && i < spanEnd) {
                                return true;
                            }
                            if (i >= spanEnd) {
                                return false;
                            }
                        }
                    }
                }
                return false;
            } catch (Exception e) {
                udd.s("tt4", String.format(Locale.ENGLISH, "Can't know is emoji at position %s", charSequence), e);
            }
        }
        return false;
    }

    @Override // defpackage.nu4
    public final List c(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return Collections.emptyList();
        }
        try {
            CharSequence charSequenceG = this.a.g(0, charSequence.length(), charSequence, Integer.MAX_VALUE, 1);
            if (!(charSequenceG instanceof Spanned)) {
                return Collections.emptyList();
            }
            Spanned spanned = (Spanned) charSequenceG;
            ite[] iteVarArr = (ite[]) spanned.getSpans(0, spanned.length(), ite.class);
            if (iteVarArr == null || iteVarArr.length == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList(iteVarArr.length);
            for (ite iteVar : iteVarArr) {
                int spanStart = spanned.getSpanStart(iteVar);
                int spanEnd = spanned.getSpanEnd(iteVar);
                try {
                    arrayList.add(spanned.subSequence(spanStart, spanEnd));
                } catch (Exception unused) {
                    udd.r("tt4", String.format(Locale.ENGLISH, "Can't create emoji span: start = %d, end = %d, text = %s", Integer.valueOf(spanStart), Integer.valueOf(spanEnd), charSequence));
                }
            }
            return arrayList;
        } catch (Throwable th) {
            udd.u("tt4", th, "Can't get emoji tokens %s", charSequence);
            return Collections.emptyList();
        }
    }

    @Override // defpackage.nu4
    public final CharSequence e(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return "";
        }
        try {
            CharSequence charSequenceG = this.a.g(0, charSequence.length(), charSequence, Integer.MAX_VALUE, 1);
            return charSequenceG == null ? "" : charSequenceG;
        } catch (Exception e) {
            udd.s("tt4", String.format(Locale.ENGLISH, "Can't process emoji %s", charSequence), e);
            return charSequence;
        }
    }

    @Override // defpackage.nu4
    public final boolean g(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return false;
        }
        List listC = c(charSequence);
        if (listC.isEmpty()) {
            return false;
        }
        String strTrim = charSequence.toString().trim();
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            String string = ((CharSequence) it.next()).toString();
            if (!strTrim.startsWith(string)) {
                return false;
            }
            strTrim = strTrim.replaceFirst(Pattern.quote(string), "").trim();
        }
        return strTrim.length() == 0;
    }
}
