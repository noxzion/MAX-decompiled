package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* loaded from: classes2.dex */
public final class jv4 implements TextWatcher {
    public final /* synthetic */ int a;
    public boolean b;
    public final Object c;

    public /* synthetic */ jv4(int i, Object obj) {
        this.a = i;
        this.c = obj;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ite[] iteVarArr;
        Object value;
        grd grdVar;
        Object value2;
        int i;
        Object[] spans;
        switch (this.a) {
            case 0:
                if (!TextUtils.isEmpty(editable) && !this.b) {
                    this.b = true;
                    String string = editable.toString();
                    if (!TextUtils.isEmpty(string)) {
                        for (CharSequence charSequence : ((nu4) this.c).c(string)) {
                            int iIndexOf = string.indexOf(charSequence.toString());
                            if (iIndexOf >= 0 && ((iteVarArr = (ite[]) editable.getSpans(iIndexOf, charSequence.length() + iIndexOf, ite.class)) == null || iteVarArr.length <= 0)) {
                                editable.replace(iIndexOf, charSequence.length() + iIndexOf, charSequence);
                            }
                        }
                    }
                    this.b = false;
                    break;
                }
                break;
            default:
                jq8 jq8Var = (jq8) this.c;
                grd grdVar2 = jq8Var.P0;
                do {
                    value = grdVar2.getValue();
                    ((Number) value).intValue();
                } while (!grdVar2.b(value, Integer.valueOf(jq8Var.c.getSelectionEnd())));
                do {
                    grdVar = jq8Var.N0;
                    value2 = grdVar.getValue();
                    spans = null;
                } while (!grdVar.b(value2, editable != null ? editable.subSequence(0, editable.length()) : null));
                s59 s59Var = km4.y0;
                if (editable == null || h0e.c0(editable) || !this.b) {
                    jq8Var.k(s59Var.r(jq8Var));
                }
                if (editable != null) {
                    try {
                        spans = editable.getSpans(0, editable.length(), oe.class);
                    } catch (Throwable unused) {
                    }
                    if (spans == null) {
                        spans = new oe[0];
                    }
                    for (oe oeVar : (oe[]) spans) {
                        ((ak) oeVar).w0.start();
                    }
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                break;
            default:
                this.b = !(charSequence == null || h0e.c0(charSequence));
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = this.a;
    }
}
