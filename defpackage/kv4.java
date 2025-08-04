package defpackage;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

/* loaded from: classes.dex */
public final class kv4 implements TextWatcher {
    public final EditText a;
    public final boolean b;
    public iv4 c;
    public int o = Integer.MAX_VALUE;
    public int X = 0;
    public boolean Y = true;

    public kv4(EditText editText, boolean z) {
        this.a = editText;
        this.b = z;
    }

    public static void a(EditText editText, int i) {
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            pt4.a().h(editableText);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        EditText editText = this.a;
        if (editText.isInEditMode() || !this.Y) {
            return;
        }
        if ((this.b || pt4.p != null) && i2 <= i3 && (charSequence instanceof Spannable)) {
            int iB = pt4.a().b();
            if (iB != 0) {
                if (iB == 1) {
                    pt4.a().g(i, i + i3, (Spannable) charSequence, this.o, this.X);
                    return;
                } else if (iB != 3) {
                    return;
                }
            }
            pt4 pt4VarA = pt4.a();
            if (this.c == null) {
                this.c = new iv4(editText);
            }
            pt4VarA.i(this.c);
        }
    }
}
