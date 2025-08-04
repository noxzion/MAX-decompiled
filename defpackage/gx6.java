package defpackage;

import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* loaded from: classes.dex */
public final class gx6 extends InputConnectionWrapper {
    public final /* synthetic */ hy5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gx6(InputConnection inputConnection, hy5 hy5Var) {
        super(inputConnection, false);
        this.a = hy5Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        mv4 mv4Var;
        if (inputContentInfo == null) {
            mv4Var = null;
        } else {
            mv4Var = new mv4(16, new lv1(inputContentInfo));
        }
        if (this.a.f(mv4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
