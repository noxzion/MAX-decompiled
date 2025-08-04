package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import java.util.WeakHashMap;

/* loaded from: classes2.dex */
public final /* synthetic */ class we9 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ View c;

    public /* synthetic */ we9(int i, View view, boolean z) {
        this.a = i;
        this.b = z;
        this.c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qsf qsfVar;
        View view = this.c;
        boolean z = this.b;
        switch (this.a) {
            case 0:
                if (z) {
                    view.setVisibility(0);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    view.setVisibility(8);
                    break;
                }
                break;
            default:
                if (z) {
                    WeakHashMap weakHashMap = eaf.a;
                    if (Build.VERSION.SDK_INT >= 30) {
                        qsfVar = aaf.c(view);
                    } else {
                        Context context = view.getContext();
                        while (true) {
                            if (context instanceof ContextWrapper) {
                                if (context instanceof Activity) {
                                    Window window = ((Activity) context).getWindow();
                                    if (window != null) {
                                        qsfVar = new qsf(window, view);
                                    }
                                } else {
                                    context = ((ContextWrapper) context).getBaseContext();
                                }
                            }
                        }
                        qsfVar = null;
                    }
                    if (qsfVar != null) {
                        qsfVar.a.K(8);
                        break;
                    }
                }
                ((InputMethodManager) hq3.b(view.getContext(), InputMethodManager.class)).showSoftInput(view, 1);
                break;
        }
    }

    public /* synthetic */ we9(View view) {
        this.a = 2;
        this.c = view;
        this.b = false;
    }
}
