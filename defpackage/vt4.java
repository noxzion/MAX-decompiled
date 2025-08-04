package defpackage;

import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* loaded from: classes.dex */
public final class vt4 {
    public final afc a;
    public int b = Integer.MAX_VALUE;
    public int c = 0;

    public vt4(EditText editText, boolean z) {
        e07.o(editText, "editText cannot be null");
        afc afcVar = new afc();
        afcVar.a = editText;
        kv4 kv4Var = new kv4(editText, z);
        afcVar.b = kv4Var;
        editText.addTextChangedListener(kv4Var);
        if (wt4.b == null) {
            synchronized (wt4.a) {
                try {
                    if (wt4.b == null) {
                        wt4 wt4Var = new wt4();
                        try {
                            wt4.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, wt4.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        wt4.b = wt4Var;
                    }
                } finally {
                }
            }
        }
        editText.setEditableFactory(wt4.b);
        this.a = afcVar;
    }

    public final cu4 a(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        afc afcVar = this.a;
        afcVar.getClass();
        if (!(inputConnection instanceof cu4)) {
            inputConnection = new cu4((EditText) afcVar.a, inputConnection, editorInfo);
        }
        return (cu4) inputConnection;
    }
}
