package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.b;
import com.my.tracker.MyTrackerConfig;
import java.util.Iterator;
import java.util.Map;
import one.me.chats.picker.PickerChatsListWidget;
import one.me.chats.picker.PickerChatsTabWidget;
import one.me.chats.picker.chats.PickerChatsListWidget2;
import one.me.chats.picker.chats.PickerChatsTabWidget2;
import one.me.profileedit.screens.changelink.ProfileChangeLinkScreen;
import one.me.sdk.arch.Widget;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.RTCStatsCollectorCallback;
import org.webrtc.RTCStatsReport;
import org.webrtc.StatsReport;
import ru.ok.messages.media.trim.rangeSeekBar.RangeSeekBarView;
import ru.ok.tamtam.android.prefs.PmsKey;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class ss8 implements xz2, j26, iba, xw6, mr6, of3, uw9, r3e, MyTrackerConfig.Logger, bid, RTCStatsCollectorCallback, ps5, au, otc, yv0, tn1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ss8(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.iba
    public void J(jba jbaVar) {
        jba jbaVar2 = jba.X;
        z63 z63Var = (z63) this.b;
        if (jbaVar == jbaVar2) {
            ((a73) z63Var).makeCompleting$kotlinx_coroutines_core(Boolean.TRUE);
        } else {
            ((a73) z63Var).makeCompleting$kotlinx_coroutines_core(Boolean.FALSE);
        }
    }

    @Override // defpackage.uw9
    public nsf M(View view, nsf nsfVar) {
        switch (this.a) {
            case 8:
                ze9 ze9Var = (ze9) this.b;
                ViewGroup viewGroup = ze9Var.Y;
                int iB = nsfVar.b();
                if (viewGroup.getPaddingLeft() != iB) {
                    viewGroup.setPadding(iB, viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                }
                ViewGroup viewGroup2 = ze9Var.Y;
                int iC = nsfVar.c();
                if (viewGroup2.getPaddingRight() != iC) {
                    viewGroup2.setPadding(viewGroup2.getPaddingLeft(), viewGroup2.getPaddingTop(), iC, viewGroup2.getPaddingBottom());
                    break;
                }
                break;
            default:
                jf9 jf9Var = (jf9) this.b;
                ViewGroup viewGroup3 = jf9Var.D0;
                int iB2 = nsfVar.b();
                if (viewGroup3.getPaddingLeft() != iB2) {
                    viewGroup3.setPadding(iB2, viewGroup3.getPaddingTop(), viewGroup3.getPaddingRight(), viewGroup3.getPaddingBottom());
                }
                ViewGroup viewGroup4 = jf9Var.D0;
                int iC2 = nsfVar.c();
                if (viewGroup4.getPaddingRight() != iC2) {
                    viewGroup4.setPadding(viewGroup4.getPaddingLeft(), viewGroup4.getPaddingTop(), iC2, viewGroup4.getPaddingBottom());
                }
                at7.e(jf9Var.D0, nsfVar.a());
                break;
        }
        return nsfVar;
    }

    @Override // defpackage.yv0
    public void a(long j, long j2, long j3) {
        sl4 sl4Var = ((mgb) this.b).e;
        if (sl4Var == null) {
            return;
        }
        ((ll4) sl4Var).b((j == -1 || j == 0) ? -1.0f : (j2 * 100.0f) / j, j, j2);
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        Object obj2 = this.b;
        switch (this.a) {
            case 6:
                m00 m00Var = (m00) obj;
                int iOrdinal = ((o10) obj2).a.ordinal();
                if (iOrdinal == 2) {
                    a10 a10Var = m00Var.b;
                    if (a10Var == null) {
                        a10Var = a10.A0;
                    }
                    z00 z00VarB = a10Var.b();
                    z00VarB.g = null;
                    m00Var.b = new a10(z00VarB);
                    break;
                } else if (iOrdinal == 3) {
                    k10 k10VarA = m00Var.c().a();
                    k10VarA.a = 0L;
                    k10VarA.l = null;
                    m00Var.d = new n10(k10VarA);
                    break;
                } else if (iOrdinal == 5) {
                    i10 i10Var = m00Var.f;
                    if (i10Var == null) {
                        i10Var = i10.p;
                    }
                    h10 h10Var = new h10();
                    long j = i10Var.a;
                    h10Var.d = i10Var.b;
                    h10Var.b = i10Var.c;
                    h10Var.c = i10Var.d;
                    h10Var.f = i10Var.e;
                    h10Var.g = i10Var.f;
                    h10Var.i = i10Var.g;
                    h10Var.h = i10Var.h;
                    h10Var.e = i10Var.i;
                    h10Var.j = i10Var.j;
                    h10Var.k = i10Var.k;
                    h10Var.l = i10Var.l;
                    h10Var.m = i10Var.m;
                    h10Var.n = i10Var.n;
                    h10Var.o = i10Var.o;
                    h10Var.a = 0L;
                    m00Var.f = h10Var.a();
                    break;
                } else if (iOrdinal == 9) {
                    u00 u00VarA = m00Var.b().a();
                    u00VarA.a = 0L;
                    u00VarA.d = null;
                    m00Var.r = new v00(u00VarA);
                    break;
                }
                break;
            case 7:
                ((al7) ((q98) obj2)).p(((Long) obj).longValue());
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                ((i6g) obj2).o = (sd0) obj;
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                ((bd4) obj2).getClass();
                udd.s("bd4", "onError", (Throwable) obj);
                break;
            default:
                yia yiaVar = (yia) obj;
                RangeSeekBarView rangeSeekBarView = (RangeSeekBarView) obj2;
                rangeSeekBarView.K0.append(((Long) yiaVar.a).longValue(), (Bitmap) yiaVar.b);
                rangeSeekBarView.invalidate();
                break;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public ch7 mo45apply(Object obj) {
        return ((e3b) this.b).d.o();
    }

    public void b(x87 x87Var) {
        st1 st1Var;
        k3b k3bVar = (k3b) this.b;
        k3bVar.getClass();
        if (!(x87Var instanceof wvf) || (st1Var = k3bVar.z0) == null) {
            return;
        }
        wvf wvfVar = (wvf) x87Var;
        if (st1Var.h() && st1Var.s) {
            gt0.i();
            yvf yvfVar = (yvf) st1Var.u.d();
            if (yvfVar == null) {
                return;
            }
            float fC = yvfVar.c();
            float f = wvfVar.d;
            st1Var.o(Math.min(Math.max(fC * (f > 1.0f ? us8.g(f, 1.0f, 2.0f, 1.0f) : 1.0f - ((1.0f - f) * 2.0f)), yvfVar.b()), yvfVar.a()));
        }
    }

    @Override // defpackage.xz2
    public boolean e(ClickableSpan clickableSpan, int i, int i2, String str, sf7 sf7Var, MotionEvent motionEvent) {
        xz2 xz2Var = ((ts8) this.b).o;
        if (xz2Var != null) {
            return xz2Var.e(clickableSpan, i, i2, str, sf7Var, motionEvent);
        }
        return false;
    }

    @Override // defpackage.mr6
    public void f(nr6 nr6Var) {
        d39 d39Var = (d39) this.b;
        synchronized (d39Var.a) {
            d39Var.c++;
        }
        d39Var.e(nr6Var);
    }

    @Override // defpackage.r3e
    public Object get() {
        ef9 ef9Var = (ef9) this.b;
        ef9Var.getClass();
        StringBuilder sb = new StringBuilder("    ");
        int i = cic.y2;
        Context context = (Context) ef9Var.b;
        sb.append(context.getString(i));
        SpannableString spannableString = new SpannableString(sb.toString());
        Drawable drawableB = gq3.b(context, zhc.B);
        if (drawableB != null) {
            drawableB.setBounds(0, 0, drawableB.getIntrinsicWidth(), drawableB.getIntrinsicHeight());
            drawableB.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            spannableString.setSpan(new k1f(drawableB), 0, 3, 17);
        }
        return spannableString;
    }

    @Override // defpackage.otc
    public int i(int i) {
        int l0 = ((q8b) ((pg7) ((ProfileChangeLinkScreen) this.b).Y.C(i))).getL0();
        if ((536870911 & l0) == 2048) {
            return 0;
        }
        if (jjd.t(l0)) {
            return 1;
        }
        if (jjd.v(l0)) {
            return 2;
        }
        return jjd.u(l0) ? 3 : 4;
    }

    @Override // defpackage.bid
    public void j(final ihd ihdVar) {
        ((cia) this.b).d.invoke(new jsd() { // from class: aia
            @Override // defpackage.jsd
            public final void a(StatsReport[] statsReportArr, StatsReport[] statsReportArr2, xp0[] xp0VarArr, Map map, sl1 sl1Var) {
                ((ihd) ihdVar).a(statsReportArr);
            }
        });
    }

    @Override // com.my.tracker.MyTrackerConfig.Logger
    public void log(int i, String str, Throwable th) {
        Object next;
        if (i >= ((int) ((vqc) this.b).o(PmsKey.f83mytrackerloglevel, 4))) {
            tn7.c.getClass();
            Iterator it = tn7.z0.iterator();
            while (true) {
                u1 u1Var = (u1) it;
                if (!u1Var.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = u1Var.next();
                    if (((tn7) next).a == i) {
                        break;
                    }
                }
            }
            tn7 tn7Var = (tn7) next;
            if (tn7Var == null) {
                tn7Var = tn7.o;
            }
            udd.K(tn7Var, "OneMeMyTracker", str, th);
        }
    }

    @Override // org.webrtc.RTCStatsCollectorCallback
    public void onStatsDelivered(RTCStatsReport rTCStatsReport) {
        ((zrd) this.b).a(new yrd(rTCStatsReport));
    }

    @Override // defpackage.ps5
    public Widget t(String str, b bVar) {
        Object obj = this.b;
        switch (this.a) {
            case LangUtils.HASH_SEED /* 17 */:
                k77[] k77VarArr = PickerChatsTabWidget.z0;
                PickerChatsTabWidget pickerChatsTabWidget = (PickerChatsTabWidget) obj;
                pickerChatsTabWidget.getClass();
                k77 k77Var = PickerChatsTabWidget.z0[0];
                PickerChatsListWidget pickerChatsListWidget = new PickerChatsListWidget(str, ((inc) pickerChatsTabWidget.a.a(pickerChatsTabWidget)).a, null);
                pickerChatsListWidget.Z = bVar;
                if (pickerChatsListWidget.isAttached()) {
                    pickerChatsListWidget.n0().setRecycledViewPool(bVar);
                }
                return pickerChatsListWidget;
            default:
                k77[] k77VarArr2 = PickerChatsTabWidget2.C0;
                PickerChatsTabWidget2 pickerChatsTabWidget2 = (PickerChatsTabWidget2) obj;
                pickerChatsTabWidget2.getClass();
                k77[] k77VarArr3 = PickerChatsTabWidget2.C0;
                k77 k77Var2 = k77VarArr3[0];
                String str2 = ((inc) pickerChatsTabWidget2.a.a(pickerChatsTabWidget2)).a;
                k77 k77Var3 = k77VarArr3[1];
                boolean zBooleanValue = ((Boolean) pickerChatsTabWidget2.b.a(pickerChatsTabWidget2)).booleanValue();
                k77 k77Var4 = k77VarArr3[2];
                PickerChatsListWidget2 pickerChatsListWidget2 = new PickerChatsListWidget2(str, str2, (q72) pickerChatsTabWidget2.c.a(pickerChatsTabWidget2), false, zBooleanValue, pickerChatsTabWidget2.X, 8, null);
                pickerChatsListWidget2.y0 = bVar;
                if (pickerChatsListWidget2.isAttached()) {
                    pickerChatsListWidget2.o0().setRecycledViewPool(bVar);
                }
                return pickerChatsListWidget2;
        }
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        xq1 xq1Var = (xq1) this.b;
        xq1Var.c = sn1Var;
        return "RequestCompleteListener[" + xq1Var + "]";
    }

    public /* synthetic */ ss8(ur3 ur3Var, x7c x7cVar) {
        this.a = 27;
        this.b = ur3Var;
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        ir1 ir1Var;
        switch (this.a) {
            case 1:
                et8 et8Var = (et8) obj;
                at8 at8Var = new at8();
                ys8 ys8Var = (ys8) this.b;
                dr8 dr8Var = ys8Var.a;
                l10 l10Var = null;
                if (dr8Var == null) {
                    ir1Var = null;
                } else {
                    ir1Var = new ir1();
                    ir1Var.b = dr8Var.b;
                    ir1Var.a = dr8Var.a;
                    ir1Var.c = dr8Var.c;
                }
                at8Var.a = ir1Var;
                at8Var.c = ys8Var.c;
                at8Var.b = ys8Var.b;
                at8Var.d = ys8Var.d;
                f3f f3fVar = ys8Var.e;
                if (f3fVar != null) {
                    l10Var = new l10();
                    l10Var.c = f3fVar.c;
                    l10Var.b = f3fVar.b;
                    l10Var.a = f3fVar.a;
                    l10Var.d = f3fVar.d;
                }
                at8Var.e = l10Var;
                et8Var.getClass();
                return new y63(2, new uh(et8Var, 12, at8Var));
            case 2:
                et8 et8Var2 = (et8) obj;
                dr8 dr8Var2 = (dr8) this.b;
                long j = dr8Var2.a;
                et8Var2.getClass();
                return new y63(2, new ct8(et8Var2, j, dr8Var2.b, dr8Var2.c));
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new sd0(new BitmapDrawable((Resources) this.b, (Bitmap) obj));
            case 26:
                b2c b2cVar = (b2c) obj;
                b2cVar.getClass();
                return new y63(2, new uh(b2cVar, 20, (c2c) this.b));
            default:
                return (ax7) this.b;
        }
    }
}
