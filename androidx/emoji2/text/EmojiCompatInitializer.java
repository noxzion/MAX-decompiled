package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import defpackage.gvf;
import defpackage.jj7;
import defpackage.nc7;
import defpackage.pc7;
import defpackage.pt4;
import defpackage.rt4;
import defpackage.tt5;
import defpackage.tw6;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public class EmojiCompatInitializer implements tw6 {
    @Override // defpackage.tw6
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // defpackage.tw6
    public final /* bridge */ /* synthetic */ Object b(Context context) {
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object objS;
        tt5 tt5Var = new tt5(new gvf(context));
        tt5Var.g = 1;
        pt4.c(tt5Var);
        jj7 jj7VarA = jj7.A(context);
        jj7VarA.getClass();
        synchronized (jj7.w0) {
            try {
                objS = ((HashMap) jj7VarA.a).get(ProcessLifecycleInitializer.class);
                if (objS == null) {
                    objS = jj7VarA.s(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        pc7 pc7VarR = ((nc7) objS).R();
        pc7VarR.a(new rt4(this, pc7VarR));
    }
}
