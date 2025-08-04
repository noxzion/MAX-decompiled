package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.support.v4.media.MediaBrowserCompat;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class s18 implements Runnable {
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ s18(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.a = i;
        this.Y = obj;
        this.b = obj2;
        this.c = obj3;
        this.o = obj4;
        this.X = obj5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                IBinder binder = ((v18) ((u18) this.b)).a.getBinder();
                x3a x3aVar = (x3a) this.Y;
                l18 l18Var = (l18) ((wd8) x3aVar.b).X.get(binder);
                if (l18Var == null) {
                    return;
                }
                wd8 wd8Var = (wd8) x3aVar.b;
                wd8Var.getClass();
                HashMap map = l18Var.f;
                String str = (String) this.c;
                List arrayList = (List) map.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    IBinder iBinder = (IBinder) this.o;
                    Bundle bundle = (Bundle) this.X;
                    if (!zHasNext) {
                        arrayList.add(new yia(iBinder, bundle));
                        map.put(str, arrayList);
                        k18 k18Var = new k18(wd8Var, str, l18Var, str, bundle);
                        wd8Var.Y = l18Var;
                        if (bundle == null) {
                            k18Var.c();
                        } else {
                            k18Var.b = 1;
                            k18Var.c();
                        }
                        wd8Var.Y = null;
                        if (k18Var.a) {
                            wd8Var.Y = null;
                            return;
                        }
                        throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + l18Var.a + " id=" + str);
                    }
                    yia yiaVar = (yia) it.next();
                    if (iBinder == yiaVar.a) {
                        Bundle bundle2 = (Bundle) yiaVar.b;
                        if (bundle == bundle2) {
                            return;
                        }
                        if (bundle == null) {
                            oyb.l(bundle2);
                            if (bundle2.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle2.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1) == -1) {
                                return;
                            }
                        } else if (bundle2 == null) {
                            if (bundle.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1) == -1) {
                                return;
                            }
                        } else if (bundle.getInt("android.media.browse.extra.PAGE", -1) == bundle2.getInt("android.media.browse.extra.PAGE", -1) && bundle.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1) == bundle2.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1)) {
                            return;
                        }
                    }
                }
                break;
            case 1:
                ccd ccdVar = (ccd) this.Y;
                ArrayList arrayList2 = ccdVar.w0;
                WeakHashMap weakHashMap = eaf.a;
                View view = (View) this.b;
                arrayList2.remove(t9f.k(view));
                ccdVar.x0.add(new bcd(view, (ViewGroup) view.getParent()));
                ((ViewGroup) view.getParent()).removeView(view);
                if (ccdVar.w0.size() == 0) {
                    View view2 = (View) this.c;
                    view2.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) this.o);
                    view2.setVisibility(4);
                    ((k40) this.X).g();
                    return;
                }
                return;
            default:
                try {
                    if (!(((b4d) this.b).a instanceof r0)) {
                        String string = ((UUID) this.c).toString();
                        ztf ztfVarL = ((atf) this.Y).c.l(string);
                        if (ztfVarL == null || ztfVarL.b.a()) {
                            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                        }
                        ((t4b) ((atf) this.Y).b).g(string, (hu5) this.o);
                        ((Context) this.X).startService(b8e.c((Context) this.X, vx3.o(ztfVarL), (hu5) this.o));
                    }
                    ((b4d) this.b).j(null);
                    return;
                } catch (Throwable th) {
                    ((b4d) this.b).k(th);
                    return;
                }
        }
    }
}
