package ru.ok.messages.messages.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import defpackage.eo8;
import defpackage.fo8;
import defpackage.go8;
import defpackage.gx6;
import defpackage.hy5;
import defpackage.jae;
import defpackage.jv4;
import defpackage.nqc;
import defpackage.o2a;
import defpackage.ut4;
import defpackage.uu4;
import defpackage.vl;
import defpackage.ylb;
import one.me.android.OneMeApplication;

/* loaded from: classes2.dex */
public class MessageComposeEditText extends ut4 {
    public static final /* synthetic */ int A0 = 0;

    public MessageComposeEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, ylb.editTextStyle);
        ((OneMeApplication) ((jae) context.getApplicationContext())).getClass();
        uu4 uu4Var = (uu4) nqc.a.getAccessor().c(uu4.class);
        if (!uu4Var.e) {
            addTextChangedListener(new jv4(0, uu4Var));
        }
        ((o2a) vl.b()).b();
        setReplaceTextSmiles(vl.o.a().c.g.getBoolean("app.messages.replace.emoji", false));
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection == null) {
            return null;
        }
        editorInfo.contentMimeTypes = new String[]{"image/jpeg", "image/png", "image/gif"};
        return new gx6(inputConnectionOnCreateInputConnection, new hy5(27, this));
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        return (i == 4 && keyEvent.getAction() == 0) ? super.onKeyPreIme(i, keyEvent) : super.onKeyPreIme(i, keyEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        getParent().requestDisallowInterceptTouchEvent(true);
    }

    @Override // android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
    }

    public void setListener(eo8 eo8Var) {
    }

    public void setMIUITextSelectListener(fo8 fo8Var) {
    }

    public void setTextSelectListener(go8 go8Var) {
    }
}
