package androidx.loader.app;

import android.os.Looper;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import defpackage.bbf;
import defpackage.fmd;
import defpackage.fzd;
import defpackage.fzf;
import defpackage.hr1;
import defpackage.l2g;
import defpackage.m7c;
import defpackage.mj7;
import defpackage.nc7;
import defpackage.nj7;
import defpackage.u5g;
import defpackage.xy6;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.Set;

/* loaded from: classes.dex */
public final class b {
    public final nc7 a;
    public final LoaderManagerImpl$LoaderViewModel b;

    public b(nc7 nc7Var, bbf bbfVar) {
        this.a = nc7Var;
        this.b = (LoaderManagerImpl$LoaderViewModel) new fzd(bbfVar, LoaderManagerImpl$LoaderViewModel.d).a(m7c.a(LoaderManagerImpl$LoaderViewModel.class));
    }

    public final void a(String str, PrintWriter printWriter) {
        LoaderManagerImpl$LoaderViewModel loaderManagerImpl$LoaderViewModel = this.b;
        if (loaderManagerImpl$LoaderViewModel.b.c <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Loaders:");
        String str2 = str + "    ";
        int i = 0;
        while (true) {
            fmd fmdVar = loaderManagerImpl$LoaderViewModel.b;
            if (i >= fmdVar.c) {
                return;
            }
            mj7 mj7Var = (mj7) fmdVar.b[i];
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(loaderManagerImpl$LoaderViewModel.b.a[i]);
            printWriter.print(": ");
            printWriter.println(mj7Var.toString());
            printWriter.print(str2);
            printWriter.print("mId=");
            printWriter.print(mj7Var.l);
            printWriter.print(" mArgs=");
            printWriter.println(mj7Var.m);
            printWriter.print(str2);
            printWriter.print("mLoader=");
            printWriter.println(mj7Var.n);
            l2g l2gVar = mj7Var.n;
            String strG = hr1.g(str2, "  ");
            l2gVar.getClass();
            printWriter.print(strG);
            printWriter.print("mId=");
            printWriter.print(l2gVar.a);
            printWriter.print(" mListener=");
            printWriter.println(l2gVar.b);
            if (l2gVar.c || l2gVar.f) {
                printWriter.print(strG);
                printWriter.print("mStarted=");
                printWriter.print(l2gVar.c);
                printWriter.print(" mContentChanged=");
                printWriter.print(l2gVar.f);
                printWriter.print(" mProcessingChange=");
                printWriter.println(false);
            }
            if (l2gVar.d || l2gVar.e) {
                printWriter.print(strG);
                printWriter.print("mAbandoned=");
                printWriter.print(l2gVar.d);
                printWriter.print(" mReset=");
                printWriter.println(l2gVar.e);
            }
            if (l2gVar.h != null) {
                printWriter.print(strG);
                printWriter.print("mTask=");
                printWriter.print(l2gVar.h);
                printWriter.print(" waiting=");
                l2gVar.h.getClass();
                printWriter.println(false);
            }
            if (l2gVar.i != null) {
                printWriter.print(strG);
                printWriter.print("mCancellingTask=");
                printWriter.print(l2gVar.i);
                printWriter.print(" waiting=");
                l2gVar.i.getClass();
                printWriter.println(false);
            }
            if (mj7Var.p != null) {
                printWriter.print(str2);
                printWriter.print("mCallbacks=");
                printWriter.println(mj7Var.p);
                nj7 nj7Var = mj7Var.p;
                nj7Var.getClass();
                printWriter.print(str2 + "  ");
                printWriter.print("mDeliveredData=");
                printWriter.println(nj7Var.b);
            }
            printWriter.print(str2);
            printWriter.print("mData=");
            l2g l2gVar2 = mj7Var.n;
            Object objD = mj7Var.d();
            l2gVar2.getClass();
            StringBuilder sb = new StringBuilder(64);
            xy6.e(sb, objD);
            sb.append("}");
            printWriter.println(sb.toString());
            printWriter.print(str2);
            printWriter.print("mStarted=");
            printWriter.println(mj7Var.c > 0);
            i++;
        }
    }

    public final l2g b(u5g u5gVar) {
        LoaderManagerImpl$LoaderViewModel loaderManagerImpl$LoaderViewModel = this.b;
        if (loaderManagerImpl$LoaderViewModel.c) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        mj7 mj7Var = (mj7) loaderManagerImpl$LoaderViewModel.b.c(0);
        nc7 nc7Var = this.a;
        if (mj7Var != null) {
            l2g l2gVar = mj7Var.n;
            nj7 nj7Var = new nj7(l2gVar, u5gVar);
            mj7Var.e(nc7Var, nj7Var);
            nj7 nj7Var2 = mj7Var.p;
            if (nj7Var2 != null) {
                mj7Var.j(nj7Var2);
            }
            mj7Var.o = nc7Var;
            mj7Var.p = nj7Var;
            return l2gVar;
        }
        try {
            loaderManagerImpl$LoaderViewModel.c = true;
            SignInHubActivity signInHubActivity = (SignInHubActivity) u5gVar.b;
            Set set = fzf.b;
            synchronized (set) {
            }
            l2g l2gVar2 = new l2g(signInHubActivity, set);
            if (l2g.class.isMemberClass() && !Modifier.isStatic(l2g.class.getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + l2gVar2);
            }
            mj7 mj7Var2 = new mj7(l2gVar2);
            loaderManagerImpl$LoaderViewModel.b.d(0, mj7Var2);
            loaderManagerImpl$LoaderViewModel.c = false;
            l2g l2gVar3 = mj7Var2.n;
            nj7 nj7Var3 = new nj7(l2gVar3, u5gVar);
            mj7Var2.e(nc7Var, nj7Var3);
            nj7 nj7Var4 = mj7Var2.p;
            if (nj7Var4 != null) {
                mj7Var2.j(nj7Var4);
            }
            mj7Var2.o = nc7Var;
            mj7Var2.p = nj7Var3;
            return l2gVar3;
        } catch (Throwable th) {
            loaderManagerImpl$LoaderViewModel.c = false;
            throw th;
        }
    }

    public final void c() {
        fmd fmdVar = this.b.b;
        int i = fmdVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            ((mj7) fmdVar.b[i2]).l();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        xy6.e(sb, this.a);
        sb.append("}}");
        return sb.toString();
    }
}
