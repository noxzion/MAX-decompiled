package defpackage;

import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class cu4 extends InputConnectionWrapper {
    public final TextView a;
    public final y76 b;

    public cu4(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        y76 y76Var = new y76(10);
        super(inputConnection, false);
        this.a = textView;
        this.b = y76Var;
        if (pt4.p != null) {
            pt4 pt4VarA = pt4.a();
            if (pt4VarA.b() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            lt4 lt4Var = pt4VarA.e;
            lt4Var.getClass();
            Bundle bundle = editorInfo.extras;
            h39 h39Var = ((o39) lt4Var.c).a;
            int iA = h39Var.a(4);
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) h39Var.o).getInt(iA + h39Var.a) : 0);
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", ((pt4) lt4Var.a).h);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        Editable editableText = this.a.getEditableText();
        this.b.getClass();
        return y76.n(this, editableText, i, i2, false) || super.deleteSurroundingText(i, i2);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        Editable editableText = this.a.getEditableText();
        this.b.getClass();
        return y76.n(this, editableText, i, i2, true) || super.deleteSurroundingTextInCodePoints(i, i2);
    }
}
