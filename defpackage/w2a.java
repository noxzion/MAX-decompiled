package defpackage;

import android.text.Editable;
import android.text.method.TextKeyListener;
import android.view.KeyEvent;
import android.view.View;
import com.google.android.material.chip.Chip;
import java.util.Map;

/* loaded from: classes2.dex */
public final class w2a extends TextKeyListener {
    public final /* synthetic */ x2a a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2a(x2a x2aVar) {
        super(TextKeyListener.Capitalize.NONE, false);
        this.a = x2aVar;
    }

    @Override // android.text.method.MetaKeyKeyListener, android.text.method.KeyListener
    public final void clearMetaKeyState(View view, Editable editable, int i) {
    }

    @Override // android.text.method.TextKeyListener, android.text.method.BaseKeyListener, android.text.method.MetaKeyKeyListener, android.text.method.KeyListener
    public final boolean onKeyDown(View view, Editable editable, int i, KeyEvent keyEvent) {
        if (i == 67) {
            x2a x2aVar = this.a;
            if (x2aVar.getEditText().getText().length() == 0 && (!x2aVar.H0.isEmpty())) {
                Map.Entry entry = (Map.Entry) o23.d0(x2aVar.H0.entrySet());
                if (((Chip) entry.getValue()).isChecked()) {
                    v2a callback = x2aVar.getCallback();
                    if (callback != null) {
                        callback.q(((Number) entry.getKey()).longValue());
                    }
                    x2aVar.c(((Number) entry.getKey()).longValue());
                } else {
                    ((Chip) entry.getValue()).setChecked(true);
                }
                return true;
            }
        }
        return super.onKeyDown(view, editable, i, keyEvent);
    }

    @Override // android.text.method.TextKeyListener, android.text.method.BaseKeyListener, android.text.method.KeyListener
    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return false;
    }

    @Override // android.text.method.TextKeyListener, android.text.method.MetaKeyKeyListener, android.text.method.KeyListener
    public final boolean onKeyUp(View view, Editable editable, int i, KeyEvent keyEvent) {
        return true;
    }
}
