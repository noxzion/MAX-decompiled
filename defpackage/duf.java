package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.IntentSender;
import android.database.Cursor;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.a;
import androidx.fragment.app.b;
import com.google.android.gms.common.api.ResolvableApiException;
import java.io.File;
import java.lang.Thread;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import one.me.sdk.uikit.common.button.OneMeButton;
import org.apache.http.HttpStatus;
import ru.ok.android.webrtc.protocol.exceptions.RtcNotificationSerializeException;
import ru.ok.messages.views.dialogs.FrgDlgPermissions;
import ru.ok.messages.views.fragments.base.FrgBase;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes.dex */
public final class duf implements yx4, om7, ms7, i36, oaa, bee {
    public static final /* synthetic */ int o = 0;
    public final Object a;
    public final Object b;
    public Object c;

    public duf(o88 o88Var, a aVar, FrameLayout frameLayout) {
        this.c = o88Var;
        this.a = aVar;
        this.b = frameLayout;
    }

    @Override // defpackage.oaa
    public void I(CharSequence charSequence) {
        oaa oaaVar = ((iea) ((jea) this.c)).a;
        if (oaaVar != null) {
            oaaVar.I(charSequence);
        }
    }

    @Override // defpackage.oaa
    public void T() {
        int iIntValue;
        int iIntValue2;
        lea leaVar = (lea) this.b;
        if (leaVar != null) {
            nea neaVar = leaVar.a;
            neaVar.J0 = false;
            int iOrdinal = neaVar.getForm().ordinal();
            if (iOrdinal == 0) {
                wia actionsHorizontalPadding = neaVar.getActionsHorizontalPadding();
                iIntValue = actionsHorizontalPadding != null ? ((Number) actionsHorizontalPadding.a).intValue() : a24.X(12 * dh4.c().getDisplayMetrics().density);
            } else if (iOrdinal == 1) {
                wia actionsHorizontalPadding2 = neaVar.getActionsHorizontalPadding();
                iIntValue = actionsHorizontalPadding2 != null ? ((Number) actionsHorizontalPadding2.a).intValue() : a24.X(16 * dh4.c().getDisplayMetrics().density);
            } else {
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                wia actionsHorizontalPadding3 = neaVar.getActionsHorizontalPadding();
                iIntValue = actionsHorizontalPadding3 != null ? ((Number) actionsHorizontalPadding3.a).intValue() : a24.X(4 * dh4.c().getDisplayMetrics().density);
            }
            int iOrdinal2 = neaVar.getForm().ordinal();
            if (iOrdinal2 == 0) {
                wia actionsHorizontalPadding4 = neaVar.getActionsHorizontalPadding();
                iIntValue2 = actionsHorizontalPadding4 != null ? ((Number) actionsHorizontalPadding4.b).intValue() : a24.X(12 * dh4.c().getDisplayMetrics().density);
            } else if (iOrdinal2 == 1) {
                wia actionsHorizontalPadding5 = neaVar.getActionsHorizontalPadding();
                iIntValue2 = actionsHorizontalPadding5 != null ? ((Number) actionsHorizontalPadding5.b).intValue() : a24.X(12 * dh4.c().getDisplayMetrics().density);
            } else {
                if (iOrdinal2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                wia actionsHorizontalPadding6 = neaVar.getActionsHorizontalPadding();
                iIntValue2 = actionsHorizontalPadding6 != null ? ((Number) actionsHorizontalPadding6.b).intValue() : a24.X(4 * dh4.c().getDisplayMetrics().density);
            }
            neaVar.setPadding(iIntValue, neaVar.getPaddingTop(), iIntValue2, neaVar.getPaddingBottom());
            View view = neaVar.G0;
            if (view instanceof raa) {
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.setMarginEnd(a24.X(12 * dh4.c().getDisplayMetrics().density));
                    view.setLayoutParams(marginLayoutParams);
                }
                View view2 = neaVar.F0;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            }
            TextView textView = neaVar.y0;
            textView.setVisibility(0);
            textView.setWidth(textView.getMeasuredWidth());
            t97 t97Var = neaVar.z0;
            if (t97Var.a()) {
                ddd dddVar = (ddd) t97Var.getValue();
                boolean z = dddVar.getVisibility() == 0;
                boolean z2 = neaVar.I0;
                if (z != z2) {
                    dddVar.setVisibility(z2 ? 0 : 8);
                    k77 k77Var = nea.L0[5];
                    dddVar.a(((Boolean) neaVar.x0.b).booleanValue());
                    neaVar.l();
                }
            }
            t97 t97Var2 = neaVar.A0;
            if (t97Var2.a()) {
                ((mz9) t97Var2.getValue()).setVisibility(0);
            }
            t97 t97Var3 = neaVar.B0;
            if (t97Var3.a()) {
                ((ImageView) t97Var3.getValue()).setVisibility(0);
            }
            OneMeButton oneMeButton = neaVar.E0;
            if (oneMeButton != null) {
                oneMeButton.setVisibility(0);
            }
        }
        oaa oaaVar = ((iea) ((jea) this.c)).a;
        if (oaaVar != null) {
            oaaVar.T();
        }
    }

    @Override // defpackage.i36, defpackage.zhd
    public void a(Object obj) {
        ct0.C((ch7) this.a, (sn1) this.b);
    }

    @Override // defpackage.ms7
    public void b(String str, List list) {
        k77[] k77VarArr = ksa.K0;
        ((ksa) this.a).r().h = null;
        boolean zF = hhd.f(str, (String) this.b);
        yv1 yv1Var = (yv1) this.c;
        if (zF) {
            yv1Var.resumeWith(list);
            return;
        }
        CancellationException cancellationException = new CancellationException("Nothing found");
        cancellationException.initCause(null);
        yv1Var.resumeWith(new kcc(cancellationException));
    }

    public hhc d(int i, byte[] bArr) throws RtcNotificationSerializeException {
        if (i == 0) {
            throw new RtcNotificationSerializeException(new IllegalArgumentException("Illegal 'format' value: null"));
        }
        if (i != 2) {
            throw new RtcNotificationSerializeException(new UnsupportedOperationException("Only binary format is supported"));
        }
        try {
            ws8 ws8VarA = lr8.a(bArr);
            try {
                int iV0 = ws8VarA.v0();
                int i2 = 0;
                gvf gvfVar = (gvf) this.a;
                switch (iV0) {
                    case 1:
                        int iX0 = ws8VarA.x0();
                        HashMap map = new HashMap();
                        while (i2 < iX0) {
                            xm1 xm1VarW0 = x87.w0(ws8VarA.z0());
                            int iV02 = ws8VarA.v0();
                            if (xm1VarW0 != null) {
                                map.put(Integer.valueOf(iV02), xm1VarW0);
                            }
                            i2++;
                        }
                        ((ConcurrentHashMap) gvfVar.b).putAll(map);
                        bp6 bp6Var = new bp6(map);
                        ws8VarA.close();
                        return bp6Var;
                    case 2:
                        int iS0 = ws8VarA.s0();
                        ArrayList arrayList = new ArrayList();
                        while (i2 < iS0) {
                            ge1 ge1VarR = gvfVar.r(ws8VarA.v0());
                            if (ge1VarR != null) {
                                arrayList.add(ge1VarR);
                            }
                            i2++;
                        }
                        x10 x10Var = new x10();
                        x10Var.a = arrayList;
                        ws8VarA.close();
                        return x10Var;
                    case 3:
                        ge1 ge1VarR2 = gvfVar.r(ws8VarA.v0());
                        gmd gmdVar = new gmd();
                        if (ge1VarR2 == null) {
                            throw new IllegalArgumentException("Illegal 'speaker' value: null");
                        }
                        gmdVar.a = ge1VarR2;
                        ws8VarA.close();
                        return gmdVar;
                    case 4:
                        int iS02 = ws8VarA.s0();
                        ArrayList arrayList2 = new ArrayList();
                        while (i2 < iS02) {
                            ge1 ge1VarR3 = gvfVar.r(ws8VarA.v0());
                            if (ge1VarR3 != null) {
                                arrayList2.add(ge1VarR3);
                            }
                            i2++;
                        }
                        nod nodVar = new nod();
                        nodVar.a = arrayList2;
                        ws8VarA.close();
                        return nodVar;
                    case 5:
                        y7f y7fVarA = ((n54) this.c).a(ws8VarA);
                        ws8VarA.close();
                        return y7fVarA;
                    case 6:
                        int iX02 = ws8VarA.x0();
                        HashMap map2 = new HashMap();
                        while (i2 < iX02) {
                            map2.put(gvfVar.r(ws8VarA.v0()), Float.valueOf(ws8VarA.v0() / 100.0f));
                            i2++;
                        }
                        zh9 zh9Var = new zh9(map2);
                        ws8VarA.close();
                        return zh9Var;
                    case 7:
                    default:
                        ws8VarA.close();
                        return null;
                    case 8:
                        oef oefVarK = ((j1c) this.b).k(ws8VarA);
                        ws8VarA.close();
                        return oefVarK;
                }
            } finally {
            }
        } catch (Throwable th) {
            throw new RtcNotificationSerializeException(new IllegalArgumentException("Unable to decode notification body: ".concat(tf6.a(bArr)), th));
        }
    }

    @Override // defpackage.i36
    public void e(Throwable th) {
        boolean z = th instanceof CancellationException;
        sn1 sn1Var = (sn1) this.b;
        if (z) {
            e07.p(null, sn1Var.d(new w4e(wn6.l(new StringBuilder(), (String) this.c, " cancelled."), th)));
        } else {
            sn1Var.b(null);
        }
    }

    @Override // defpackage.oaa
    public void f() {
        lea leaVar;
        if (((raa) this.a).A0 && (leaVar = (lea) this.b) != null) {
            leaVar.a();
        }
        oaa oaaVar = ((iea) ((jea) this.c)).a;
        if (oaaVar != null) {
            oaaVar.f();
        }
    }

    public ByteBuffer h() {
        AtomicLong atomicLong = (AtomicLong) this.c;
        long j = atomicLong.get();
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (!byteBuffer.hasRemaining()) {
            byteBuffer.clear();
            if (j < byteBuffer.capacity()) {
                byteBuffer.limit((int) j);
            }
            atomicLong.addAndGet(-byteBuffer.remaining());
        }
        return byteBuffer;
    }

    public wa6 i() {
        if (((wa6) this.c) == null) {
            this.c = (wa6) ((o2a) ((k93) ((FrgBase) this.b).t1.b)).getAccessor().c(wa6.class);
        }
        return (wa6) this.c;
    }

    @Override // defpackage.om7
    public void j() {
        udd.q("duf", "onSuccessCheckSettings");
    }

    @Override // defpackage.om7
    public void k(Exception exc) throws IntentSender.SendIntentException {
        b bVarC0;
        udd.s("duf", "onFailureCheckSettings", exc);
        i().getClass();
        if ((exc instanceof ResolvableApiException) && (bVarC0 = ((FrgBase) this.b).c0()) != null) {
            try {
                i().getClass();
                if (exc instanceof ResolvableApiException) {
                    PendingIntent pendingIntent = ((ResolvableApiException) exc).a.c;
                    if (pendingIntent != null) {
                        a24.o(pendingIntent);
                        bVarC0.startIntentSenderForResult(pendingIntent.getIntentSender(), HttpStatus.SC_MOVED_PERMANENTLY, null, 0, 0, 0);
                    }
                }
            } catch (IntentSender.SendIntentException unused) {
                udd.s("duf", "Can't resolve check settings error", exc);
                ((r4a) ((g15) this.a)).c(new HandledException("Can't resolve check settings error"), true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.zx4 l(int r21) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.duf.l(int):zx4");
    }

    public ArrayList m(String str) {
        pec pecVarA = pec.a(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        if (str == null) {
            pecVarA.W(1);
        } else {
            pecVarA.f(1, str);
        }
        aec aecVar = (aec) this.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                arrayList.add(cursorO.isNull(0) ? null : cursorO.getString(0));
            }
            return arrayList;
        } finally {
            cursorO.close();
            pecVarA.m();
        }
    }

    @Override // defpackage.oaa
    public void n() {
        lea leaVar;
        if (((raa) this.a).A0 && (leaVar = (lea) this.b) != null) {
            leaVar.a();
        }
        oaa oaaVar = ((iea) ((jea) this.c)).a;
        if (oaaVar != null) {
            oaaVar.n();
        }
    }

    @Override // defpackage.yx4
    public boolean o(int i) {
        return ((yx4) this.a).o(i) && l(i) != null;
    }

    @Override // defpackage.oaa
    public void p() {
        oaa oaaVar = ((iea) ((jea) this.c)).a;
        if (oaaVar != null) {
            oaaVar.p();
        }
    }

    public boolean q() {
        return ((ByteBuffer) this.b).hasRemaining() || ((AtomicLong) this.c).get() > 0;
    }

    @Override // defpackage.yx4
    public zx4 r(int i) {
        return l(i);
    }

    public void s(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            cuf cufVar = new cuf((String) it.next(), str);
            aec aecVar = (aec) this.a;
            aecVar.b();
            aecVar.c();
            try {
                ((qtf) this.b).C(cufVar);
                aecVar.r();
            } finally {
                aecVar.l();
            }
        }
    }

    public ThreadFactory t(String str, Integer num) {
        return (ThreadFactory) ((ConcurrentHashMap) this.c).computeIfAbsent(str, new di(13, new to1(str, this, num, 10)));
    }

    public void u(int i, String[] strArr, int[] iArr) {
        Context contextE0;
        Context contextE02;
        FrgBase frgBase = (FrgBase) this.b;
        if (i == 169) {
            if (!urd.S((FrgBase) this.b, strArr, iArr, urd.e, cic.Y1, cic.Z1) || (contextE02 = frgBase.e0()) == null) {
                return;
            }
            i().getClass();
            wa6.a(contextE02, this);
            return;
        }
        if (i == 175) {
            if (!urd.S((FrgBase) this.b, strArr, iArr, urd.f, cic.R1, cic.Z1) || (contextE0 = frgBase.e0()) == null) {
                return;
            }
            i().getClass();
            wa6.a(contextE0, this);
        }
    }

    public void v() {
        FrgBase frgBase = (FrgBase) this.b;
        Context contextE0 = frgBase.e0();
        String[] strArr = urd.e;
        if (!urd.j(contextE0, strArr)) {
            FrgDlgPermissions frgDlgPermissionsO1 = FrgDlgPermissions.o1(strArr, cic.c2, cic.a2, cic.b2, false);
            frgDlgPermissionsO1.c1(169, frgBase);
            frgDlgPermissionsO1.l1(frgBase.g0(), "ru.ok.messages.views.dialogs.FrgDlgPermissions");
        } else {
            Context contextE02 = frgBase.e0();
            if (contextE02 == null) {
                return;
            }
            i().getClass();
            wa6.a(contextE02, this);
        }
    }

    public /* synthetic */ duf(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public duf(gvf gvfVar, xwb xwbVar) {
        this.a = gvfVar;
        this.b = new j1c(gvfVar, 13, xwbVar);
        this.c = new n54(xwbVar);
    }

    public duf(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, v4a v4aVar) {
        this.a = uncaughtExceptionHandler;
        this.b = v4aVar;
        this.c = new ConcurrentHashMap();
    }

    public duf(List list, fd5 fd5Var, gd5 gd5Var) {
        this.a = list;
        this.b = fd5Var;
        this.c = gd5Var;
        System.currentTimeMillis();
    }

    public duf(aec aecVar) {
        this.a = aecVar;
        this.b = new qtf(aecVar, 2);
        this.c = new rtf(aecVar, 12);
    }

    public duf(zne zneVar, v2b v2bVar) {
        this.a = zneVar;
        this.b = zneVar.i;
        otf otfVar = new otf();
        otfVar.a = "CRASH_REPORT";
        otfVar.b = v2bVar;
        this.c = new qe4(otfVar);
    }

    public duf(ydc ydcVar) {
        ArrayList arrayList = (ArrayList) ydcVar.b;
        this.a = arrayList != null ? new zy(arrayList) : null;
        o3e o3eVar = (o3e) ydcVar.c;
        this.c = o3eVar == null ? new uz3(3, Boolean.FALSE) : o3eVar;
        this.b = (kv2) ydcVar.o;
    }

    public duf(h50 h50Var) {
        this.a = h50Var;
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(h50Var.d * LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY).order(ByteOrder.nativeOrder());
        this.b = byteBufferOrder;
        byteBufferOrder.flip();
        this.c = new AtomicLong();
    }

    public duf(g15 g15Var, FrgBase frgBase) {
        this.a = g15Var;
        this.b = frgBase;
    }

    public duf(Executor executor) {
        this.b = new Handler(Looper.getMainLooper());
        this.c = new m30(this);
        this.a = new qm(executor, 1);
    }

    public duf(String str) {
        this.a = str;
        this.b = null;
        this.c = null;
    }

    public duf(it4 it4Var) {
        sr1 sr1Var = r3f.o;
        this.c = new HashMap();
        this.a = it4Var;
        this.b = sr1Var;
    }

    public duf(File file) {
        this.a = null;
        this.b = file;
        this.c = null;
    }

    public duf(Boolean bool) {
        this.a = null;
        this.b = null;
        this.c = bool;
    }
}
