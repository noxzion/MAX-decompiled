package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.profileedit.screens.adminpermissions.ProfileEditAdminPermissionsWidget;
import one.me.profileedit.screens.changelink.ProfileChangeLinkScreen;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;
import one.me.sdk.uikit.common.button.OneMeButton;
import one.me.stickerssearch.StickersSearchScreen;
import one.me.stickerssettings.stickersscreen.StickersScreen;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class q36 implements Runnable {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ q36(ViewGroup viewGroup, Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        nl8 nl8Var;
        an6 an6Var;
        Set set;
        an6 k6gVar = null;
        switch (this.a) {
            case 0:
                i36 i36Var = (i36) this.c;
                try {
                    i36Var.a(ct0.m((Future) this.b));
                    return;
                } catch (Error | RuntimeException e) {
                    i36Var.e(e);
                    return;
                } catch (ExecutionException e2) {
                    Throwable cause = e2.getCause();
                    if (cause == null) {
                        i36Var.e(e2);
                        return;
                    } else {
                        i36Var.e(cause);
                        return;
                    }
                }
            case 1:
                i7 i7Var = (i7) this.c;
                pl8 pl8Var = i7Var.c;
                if (pl8Var != null && (nl8Var = pl8Var.X) != null) {
                    nl8Var.r(pl8Var);
                }
                View view = (View) i7Var.w0;
                if (view != null && view.getWindowToken() != null) {
                    f7 f7Var = (f7) this.b;
                    if (f7Var.b()) {
                        i7Var.H0 = f7Var;
                    } else if (f7Var.f != null) {
                        f7Var.d(0, 0, false, false);
                        i7Var.H0 = f7Var;
                    }
                }
                i7Var.J0 = null;
                return;
            case 2:
                vx3 vx3Var = (vx3) ((fte) this.b).a;
                if (vx3Var != null) {
                    vx3Var.E((Typeface) this.c);
                    return;
                }
                return;
            case 3:
                sy4 sy4Var = (sy4) this.b;
                if (((AtomicBoolean) sy4Var.b).compareAndSet(true, false)) {
                    EndlessRecyclerView2 endlessRecyclerView2 = (EndlessRecyclerView2) this.c;
                    endlessRecyclerView2.Y();
                    endlessRecyclerView2.post(new re(19, sy4Var));
                    return;
                }
                return;
            case 4:
                tge.b((TextView) this.b, (bi5) this.c);
                return;
            case 5:
                mfd mfdVar = (mfd) this.c;
                xwb xwbVar = mfdVar.b;
                StringBuilder sb = new StringBuilder("<!> send retry -> ");
                zx3 zx3Var = (zx3) this.b;
                sb.append(zx3Var);
                xwbVar.log("OKSignaling", sb.toString());
                mfdVar.g.f(zx3Var.a);
                return;
            case 6:
                ((yv1) this.b).c((sd6) this.c);
                return;
            case 7:
                String str = (String) this.b;
                if (str == null || !str.startsWith("evgeniiJsEvaluatorException")) {
                    nvf nvfVar = (nvf) this.c;
                    String str2 = (String) this.b;
                    ((ovf) nvfVar.a.o).e.lock();
                    try {
                        ((ovf) nvfVar.a.o).d = str2;
                        ((ovf) nvfVar.a.o).f.signal();
                        return;
                    } finally {
                        ue3 ue3Var = nvfVar.a;
                    }
                }
                nvf nvfVar2 = (nvf) this.c;
                ((String) this.b).substring(27);
                ue3 ue3Var2 = nvfVar2.a;
                ((ovf) ue3Var2.o).e.lock();
                try {
                    String str3 = ovf.g;
                    ((ovf) ue3Var2.o).f.signal();
                    return;
                } finally {
                    ((ovf) ue3Var2.o).e.unlock();
                }
            case 8:
                ((ay7) this.c).a((wx7) this.b);
                return;
            case 9:
                l18 l18Var = (l18) ((wd8) ((x3a) this.c).b).X.remove(((v18) ((u18) this.b)).a.getBinder());
                if (l18Var != null) {
                    u18 u18Var = l18Var.e;
                    u18Var.getClass();
                    ((v18) u18Var).a.getBinder().unlinkToDeath(l18Var, 0);
                    return;
                }
                return;
            case 10:
                ft9 ft9Var = (ft9) this.c;
                try {
                    ft9Var.a.onError((Throwable) this.b);
                    return;
                } finally {
                    ft9Var.o.f();
                }
            case 11:
                ((ov9) this.c).a.a((pn1) this.b);
                return;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                super/*android.view.View*/.invalidateDrawable((Drawable) this.c);
                return;
            case 13:
                ((jca) this.b).removeCallbacks((Runnable) this.c);
                return;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                k77[] k77VarArr = ProfileChangeLinkScreen.z0;
                ProfileChangeLinkScreen profileChangeLinkScreen = (ProfileChangeLinkScreen) this.c;
                profileChangeLinkScreen.getClass();
                RecyclerView recyclerView = (RecyclerView) profileChangeLinkScreen.y0.T0(profileChangeLinkScreen, ProfileChangeLinkScreen.z0[5]);
                recyclerView.setPadding(recyclerView.getPaddingLeft(), ((View) this.b).getMeasuredHeight(), recyclerView.getPaddingRight(), recyclerView.getPaddingBottom());
                return;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                k77[] k77VarArr2 = ProfileEditAdminPermissionsWidget.B0;
                ProfileEditAdminPermissionsWidget profileEditAdminPermissionsWidget = (ProfileEditAdminPermissionsWidget) this.b;
                profileEditAdminPermissionsWidget.getClass();
                RecyclerView recyclerView2 = (RecyclerView) profileEditAdminPermissionsWidget.x0.T0(profileEditAdminPermissionsWidget, ProfileEditAdminPermissionsWidget.B0[4]);
                OneMeButton oneMeButton = (OneMeButton) this.c;
                int measuredHeight = oneMeButton.getMeasuredHeight();
                ViewGroup.LayoutParams layoutParams = oneMeButton.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                int i = measuredHeight + (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0);
                ViewGroup.LayoutParams layoutParams2 = oneMeButton.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                recyclerView2.setPadding(recyclerView2.getPaddingLeft(), recyclerView2.getPaddingTop(), recyclerView2.getPaddingRight(), i + (marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0));
                return;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                ((yv1) this.c).c((ju3) this.b);
                return;
            case LangUtils.HASH_SEED /* 17 */:
                yv1 yv1Var = (yv1) this.b;
                try {
                    yv1Var.resumeWith(((ch7) this.c).get());
                    return;
                } catch (Throwable th) {
                    Throwable cause2 = th.getCause();
                    if (cause2 == null) {
                        cause2 = th;
                    }
                    if (th instanceof CancellationException) {
                        yv1Var.cancel(cause2);
                        return;
                    } else {
                        yv1Var.resumeWith(new kcc(cause2));
                        return;
                    }
                }
            case 18:
                try {
                    ((Runnable) this.c).run();
                    synchronized (((qm) this.b).X) {
                        ((qm) this.b).a();
                    }
                    return;
                } catch (Throwable th2) {
                    synchronized (((qm) this.b).X) {
                        ((qm) this.b).a();
                        throw th2;
                    }
                }
            case 19:
                List list = (List) this.b;
                int size = list.size();
                while (i < size) {
                    View view2 = (View) list.get(i);
                    WeakHashMap weakHashMap = eaf.a;
                    t9f.v(view2, (String) ((ccd) this.c).Z.get(t9f.k(view2)));
                    i++;
                }
                return;
            case 20:
                k77[] k77VarArr3 = StickersScreen.z0;
                RecyclerView recyclerViewL0 = ((StickersScreen) this.c).l0();
                recyclerViewL0.setPadding(recyclerViewL0.getPaddingLeft(), ((View) this.b).getMeasuredHeight(), recyclerViewL0.getPaddingRight(), recyclerViewL0.getPaddingBottom());
                return;
            case 21:
                EndlessRecyclerView2 endlessRecyclerView22 = (EndlessRecyclerView2) this.b;
                ViewGroup.LayoutParams layoutParams3 = endlessRecyclerView22.getLayoutParams();
                if (layoutParams3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                k77[] k77VarArr4 = StickersSearchScreen.y0;
                StickersSearchScreen stickersSearchScreen = (StickersSearchScreen) this.c;
                stickersSearchScreen.getClass();
                marginLayoutParams3.topMargin = ((raa) stickersSearchScreen.Y.T0(stickersSearchScreen, StickersSearchScreen.y0[2])).getMeasuredHeight();
                endlessRecyclerView22.setLayoutParams(marginLayoutParams3);
                return;
            case 22:
                iaf iafVar = ((SwipeDismissBehavior) this.c).a;
                if (iafVar == null || !iafVar.f()) {
                    return;
                }
                WeakHashMap weakHashMap2 = eaf.a;
                ((View) this.b).postOnAnimation(this);
                return;
            case 23:
                wde wdeVar = (wde) this.b;
                try {
                    wdeVar.c(((Callable) this.c).call());
                    return;
                } catch (CancellationException unused) {
                    wdeVar.a();
                    return;
                } catch (Exception e3) {
                    wdeVar.b(e3);
                    return;
                }
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                ((vpe) this.b).o = true;
                ((wpe) this.c).a.remove((vpe) this.b);
                return;
            case 25:
                if (((zsf) this.c).a.a instanceof r0) {
                    return;
                }
                try {
                    hu5 hu5Var = (hu5) ((b4d) this.b).get();
                    if (hu5Var == null) {
                        throw new IllegalStateException("Worker was marked important (" + ((zsf) this.c).c.c + ") but did not provide ForegroundInfo");
                    }
                    a24.B().t(zsf.Z, "Updating notification for " + ((zsf) this.c).c.c);
                    zsf zsfVar = (zsf) this.c;
                    b4d b4dVar = zsfVar.a;
                    ku5 ku5Var = zsfVar.X;
                    Context context = zsfVar.b;
                    UUID id = zsfVar.o.getId();
                    atf atfVar = (atf) ku5Var;
                    atfVar.getClass();
                    b4d b4dVar2 = new b4d();
                    atfVar.a.c(new s18(atfVar, b4dVar2, id, hu5Var, context, 2));
                    b4dVar.l(b4dVar2);
                    return;
                } catch (Throwable th3) {
                    ((zsf) this.c).a.k(th3);
                    return;
                }
            case 26:
                if (((nuf) this.c).F0.a instanceof r0) {
                    return;
                }
                try {
                    ((ch7) this.b).get();
                    a24.B().t(nuf.H0, "Starting work for " + ((nuf) this.c).X.c);
                    nuf nufVar = (nuf) this.c;
                    nufVar.F0.l(nufVar.Y.startWork());
                    return;
                } catch (Throwable th4) {
                    ((nuf) this.c).F0.k(th4);
                    return;
                }
            case 27:
                pd pdVar = (pd) this.c;
                dzf dzfVar = (dzf) ((qa6) pdVar.Y).y0.get((zk) pdVar.c);
                if (dzfVar == null) {
                    return;
                }
                nd3 nd3Var = (nd3) this.b;
                if ((nd3Var.b == 0 ? 1 : 0) == 0) {
                    dzfVar.m(nd3Var, null);
                    return;
                }
                pdVar.a = true;
                ok okVar = (ok) pdVar.b;
                if (okVar.j()) {
                    if (!pdVar.a || (an6Var = (an6) pdVar.o) == null) {
                        return;
                    }
                    okVar.k(an6Var, (Set) pdVar.X);
                    return;
                }
                try {
                    okVar.k(null, okVar.a());
                    return;
                } catch (SecurityException unused2) {
                    okVar.b("Failed to get service from broker.");
                    dzfVar.m(new nd3(10), null);
                    return;
                }
            case 28:
                k0g k0gVar = (k0g) this.b;
                nd3 nd3Var2 = k0gVar.b;
                i = nd3Var2.b == 0 ? 1 : 0;
                rzf rzfVar = (rzf) this.c;
                if (i != 0) {
                    q0g q0gVar = k0gVar.c;
                    a24.o(q0gVar);
                    nd3 nd3Var3 = q0gVar.c;
                    if (nd3Var3.b != 0) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(nd3Var3)), new Exception());
                        rzfVar.j.i(nd3Var3);
                        rzfVar.i.disconnect();
                        return;
                    }
                    pd pdVar2 = rzfVar.j;
                    IBinder iBinder = q0gVar.b;
                    if (iBinder != null) {
                        int i2 = x4.d;
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        k6gVar = iInterfaceQueryLocalInterface instanceof an6 ? (an6) iInterfaceQueryLocalInterface : new k6g(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                    }
                    pdVar2.getClass();
                    if (k6gVar == null || (set = rzfVar.g) == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        pdVar2.i(new nd3(4));
                    } else {
                        pdVar2.o = k6gVar;
                        pdVar2.X = set;
                        if (pdVar2.a) {
                            ((ok) pdVar2.b).k(k6gVar, set);
                        }
                    }
                } else {
                    rzfVar.j.i(nd3Var2);
                }
                rzfVar.i.disconnect();
                return;
            default:
                i2g i2gVar = (i2g) this.c;
                try {
                    Task task = (Task) i2gVar.c.l((Task) this.b);
                    if (task == null) {
                        i2gVar.onFailure(new NullPointerException("Continuation returned null"));
                        return;
                    }
                    mh4 mh4Var = cee.b;
                    task.d(mh4Var, i2gVar);
                    task.c(mh4Var, i2gVar);
                    task.a(mh4Var, i2gVar);
                    return;
                } catch (RuntimeExecutionException e4) {
                    if (e4.getCause() instanceof Exception) {
                        i2gVar.o.m((Exception) e4.getCause());
                        return;
                    } else {
                        i2gVar.o.m(e4);
                        return;
                    }
                } catch (Exception e5) {
                    i2gVar.o.m(e5);
                    return;
                }
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return q36.class.getSimpleName() + "," + ((i36) this.c);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ q36(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ q36(Object obj, Object obj2, boolean z, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    public q36(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z) {
        this.a = 22;
        this.c = swipeDismissBehavior;
        this.b = view;
    }
}
