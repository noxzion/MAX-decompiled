package defpackage;

import android.text.InputFilter;
import android.text.Spanned;

/* loaded from: classes2.dex */
public final /* synthetic */ class ac3 implements InputFilter {
    public final /* synthetic */ int a;

    public /* synthetic */ ac3(int i) {
        this.a = i;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        switch (this.a) {
            case 0:
                if (!bc3.b.a(charSequence)) {
                    break;
                }
                break;
            default:
                k77[] k77VarArr = jq8.U0;
                break;
        }
        return "";
    }
}
