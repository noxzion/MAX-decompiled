package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class i5a {
    public final Context a;
    public final w6a b;

    public i5a(Context context, w6a w6aVar) {
        this.a = context;
        this.b = w6aVar;
    }

    public final CharSequence a(String str, List list, boolean z, String... strArr) {
        int length = strArr.length;
        int i = 0;
        while (true) {
            CharSequence charSequenceF = "";
            w6a w6aVar = this.b;
            if (i >= length) {
                if (!z) {
                    return "";
                }
                if (!(!(strArr.length == 0))) {
                    return "";
                }
                CharSequence charSequenceE = w6aVar.j.e(str);
                if (strArr.length != 0) {
                    return TextUtils.concat(charSequenceE, " ", strArr[0]);
                }
                throw new NoSuchElementException("Array is empty.");
            }
            String str2 = strArr[i];
            if (str2 != null && str2.length() != 0 && udd.J(str2, list)) {
                CharSequence charSequenceE2 = w6aVar.j.e(str);
                if (udd.J(str2.toString(), list)) {
                    String string = str2.toString();
                    charSequenceF = udd.F(string, nqc.a.r().d(string.toString(), list), km4.y0.n(this.a).g());
                }
                return TextUtils.concat(charSequenceE2, " ", charSequenceF);
            }
            i++;
        }
    }
}
