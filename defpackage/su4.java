package defpackage;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class su4 implements ru4 {
    public final String a;

    @Override // defpackage.ru4
    public Object h() {
        return this;
    }

    @Override // defpackage.ru4
    public boolean n(CharSequence charSequence, int i, int i2, hte hteVar) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.a)) {
            return true;
        }
        hteVar.c = (hteVar.c & 3) | 4;
        return false;
    }
}
