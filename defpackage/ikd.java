package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class ikd implements TextWatcher {
    public final /* synthetic */ jkd a;
    public final /* synthetic */ int b;

    public ikd(jkd jkdVar, int i) {
        this.a = jkdVar;
        this.b = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        dc3 dc3Var;
        hx6 hx6VarH0;
        int length = charSequence != null ? charSequence.length() : 0;
        String string = charSequence != null ? charSequence.subSequence(i, i3 + i).toString() : null;
        String strG = "";
        if (string == null) {
            string = "";
        }
        int i4 = this.b;
        jkd jkdVar = this.a;
        if (length == 2 && string.length() == 1) {
            hc3 hc3Var = (hc3) jkdVar.K0;
            if (hc3Var.I0(i4) && string.length() == 1) {
                hx6 hx6VarH02 = hc3Var.H0(i4);
                if (hx6VarH02 != null) {
                    ((jkd) hx6VarH02).B(string);
                }
                hx6 hx6VarH03 = hc3Var.H0(i4 + 1);
                if (hx6VarH03 != null) {
                    ((jkd) hx6VarH03).L0.requestFocus();
                    return;
                }
                return;
            }
            return;
        }
        if (length > 1) {
            ((hc3) jkdVar.K0).J0(i4, String.valueOf(charSequence));
            return;
        }
        cx6 cx6Var = jkdVar.K0;
        String strValueOf = String.valueOf(charSequence);
        hc3 hc3Var2 = (hc3) cx6Var;
        if (hc3Var2.I0(i4) && strValueOf.length() == 1) {
            if (i4 < hc3Var2.getCountCells() - 1 && (hx6VarH0 = hc3Var2.H0(i4 + 1)) != null) {
                ((jkd) hx6VarH0).L0.requestFocus();
            }
            Iterator it = hc3.G0(hc3Var2).iterator();
            while (it.hasNext()) {
                strG = hr1.g(strG, ((jkd) ((hx6) it.next())).A());
            }
            if (strG.length() <= 0 || strG.length() != hc3Var2.getCountCells() || !TextUtils.isDigitsOnly(strG) || (dc3Var = hc3Var2.a2) == null) {
                return;
            }
            dc3Var.d(strG);
        }
    }
}
