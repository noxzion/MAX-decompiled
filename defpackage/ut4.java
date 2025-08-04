package defpackage;

import android.R;
import android.text.TextWatcher;

/* loaded from: classes2.dex */
public abstract class ut4 extends hi {
    public xv4 z0;

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        return i == 16908322 ? super.onTextContextMenuItem(R.id.pasteAsPlainText) : super.onTextContextMenuItem(i);
    }

    public void setReplaceTextSmiles(boolean z) {
        if (z) {
            if (this.z0 == null) {
                xv4 xv4Var = new xv4();
                this.z0 = xv4Var;
                addTextChangedListener(xv4Var);
                return;
            }
            return;
        }
        TextWatcher textWatcher = this.z0;
        if (textWatcher != null) {
            removeTextChangedListener(textWatcher);
            this.z0 = null;
        }
    }
}
