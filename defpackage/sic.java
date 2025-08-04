package defpackage;

import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import java.util.Collection;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;
import one.me.settings.privacy.ui.SettingMediaScreen;
import one.me.settings.privacy.ui.SettingsPrivacyScreen;
import one.me.stickerssettings.StickersSettingsScreen;
import ru.ok.android.externcalls.sdk.stat.supportedcodecs.SupportedCodecsApiRequest;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class sic implements bid, vic, v1b, fhc, of3, otc, xz2, uw9, j26, a87, nf3, h67, tn1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sic(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.uw9
    public nsf M(View view, nsf nsfVar) {
        up0 up0Var;
        rrd rrdVar = (rrd) this.b;
        if (rrdVar.g) {
            return nsfVar;
        }
        rrdVar.e = nsfVar;
        WindowInsets windowInsetsE = nsfVar.e();
        if (windowInsetsE != null) {
            if (Build.VERSION.SDK_INT < 31 || (up0Var = rrdVar.b.b) == null || !up0Var.c) {
                windowInsetsE = null;
            }
            if (windowInsetsE != null) {
                RoundedCorner roundedCorner = windowInsetsE.getRoundedCorner(3);
                int radius = roundedCorner != null ? roundedCorner.getRadius() : 0;
                RoundedCorner roundedCorner2 = windowInsetsE.getRoundedCorner(2);
                iMax = Math.max(radius / 2, (roundedCorner2 != null ? roundedCorner2.getRadius() : 0) / 2);
            }
        }
        rrdVar.f = iMax;
        rrdVar.c(nsfVar);
        return rrdVar.d(nsfVar);
    }

    @Override // defpackage.fhc
    public void a(ahc ahcVar, khc khcVar) {
        izc izcVar = (izc) this.b;
        izcVar.getClass();
        Integer num = ((eac) khcVar).a;
        if (num != null) {
            izcVar.H0.a.edit().putInt("estimatedPerformanceIndex", num.intValue()).apply();
        }
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        Object obj2 = this.b;
        switch (this.a) {
            case 7:
                m00 m00Var = (m00) obj;
                x00 x00Var = m00Var.v;
                if (x00Var == null) {
                    x00Var = x00.j;
                }
                w00 w00VarA = x00Var.a();
                w00VarA.a = (dm7) obj2;
                m00Var.v = w00VarA.a();
                m00Var.i = g10.c;
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                udd.s("lud", String.format(Locale.ENGLISH, "storeStickerSetsFromServer: failed for %s", (Collection) obj2), (Throwable) obj);
                break;
            case 19:
                xw3 xw3Var = (xw3) obj;
                m1e m1eVar = (m1e) obj2;
                m1eVar.getClass();
                long j = xw3Var.b;
                m1eVar.b.getClass();
                l1e l1eVar = new l1e(j, m54.k(xw3Var.c, xw3Var.a));
                m1eVar.o.add(l1eVar);
                long j2 = m1eVar.z0;
                if (j2 == -9223372036854775807L || xw3Var.b >= j2) {
                    m1eVar.a(l1eVar);
                    break;
                }
                break;
            case 20:
                ((ts6) obj2).a((xw3) obj);
                break;
            case 27:
                StringBuilder sb = new StringBuilder("process: failed for text ");
                sb.append(obj2);
                udd.s("yfe", sb.toString(), (Throwable) obj);
                break;
            default:
                ((ne8) obj2).a((yfd) obj);
                break;
        }
    }

    @Override // defpackage.vic
    /* renamed from: apply */
    public Object mo132apply(Object obj) {
        switch (this.a) {
            case 1:
                Cursor cursor = (Cursor) obj;
                xic xicVar = (xic) this.b;
                xicVar.getClass();
                while (cursor.moveToNext()) {
                    xicVar.U(cursor.getInt(0), qn7.MESSAGE_TOO_OLD, cursor.getString(1));
                }
                return null;
            case 13:
                osd osdVar = (osd) obj;
                zsd zsdVar = ((btd) this.b).b;
                zsdVar.a.put(Long.valueOf(osdVar.a), osdVar);
                tic.a(new sz(zsdVar, 12, osdVar), zsdVar.h, null, new xsd(0), null);
                return dhd.g(osdVar);
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                mud mudVar = (mud) obj;
                mudVar.getClass();
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT * FROM sticker_sets WHERE id IN (");
                long[] jArr = (long[]) this.b;
                int length = jArr == null ? 1 : jArr.length;
                a06.e(sb, length);
                sb.append(")");
                pec pecVarA = pec.a(length, sb.toString());
                if (jArr == null) {
                    pecVarA.W(1);
                } else {
                    int i = 1;
                    for (long j : jArr) {
                        pecVarA.j(i, j);
                        i++;
                    }
                }
                return new ox7(new uh(mudVar, 25, pecVarA));
            default:
                return ((ms9) obj).i(new ice((lce) this.b), Integer.MAX_VALUE);
        }
    }

    @Override // defpackage.xz2
    public boolean e(ClickableSpan clickableSpan, int i, int i2, String str, sf7 sf7Var, MotionEvent motionEvent) {
        switch (this.a) {
            case 10:
                xz2 onLinkLongClickListener = ((ubd) this.b).getOnLinkLongClickListener();
                if (onLinkLongClickListener != null && onLinkLongClickListener.e(clickableSpan, i, i2, str, sf7Var, motionEvent)) {
                    break;
                }
                break;
            default:
                xz2 onLinkLongClickListener2 = ((vfe) this.b).getOnLinkLongClickListener();
                if (onLinkLongClickListener2 != null && onLinkLongClickListener2.e(clickableSpan, i, i2, str, sf7Var, motionEvent)) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // defpackage.otc
    public int i(int i) {
        switch (this.a) {
            case 8:
                itc itcVar = (itc) ((pg7) ((SettingMediaScreen) this.b).X.C(i));
                int iA = itcVar.a();
                if (itcVar.i()) {
                    return iA;
                }
                return 0;
            case 9:
                etc etcVar = (etc) ((pg7) ((SettingsPrivacyScreen) this.b).Y.C(i));
                int iA2 = etcVar.a();
                if (etcVar.i()) {
                    return iA2;
                }
                return 0;
            default:
                dtc dtcVar = (dtc) ((pg7) ((StickersSettingsScreen) this.b).X.C(i));
                if (dtcVar.a() != 0) {
                    return dtcVar.a();
                }
                return 0;
        }
    }

    @Override // defpackage.bid
    public void j(ihd ihdVar) {
        switch (this.a) {
            case 0:
                ihdVar.a(((Callable) this.b).call());
                break;
            default:
                ((u16) ((pf8) this.b).e).invoke(new vqd(ihdVar));
                break;
        }
    }

    @Override // defpackage.h67
    public Object parse(m67 m67Var) {
        return SupportedCodecsApiRequest._get_okParser_$lambda$0((SupportedCodecsApiRequest) this.b, m67Var);
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        switch (this.a) {
            case 4:
                rwc rwcVar = (rwc) obj;
                if (!ek8.f((Set) this.b, new sic(5, rwcVar))) {
                    tk7 tk7Var = rwcVar.a;
                    if (!(tk7Var instanceof mz) && !tk7Var.c.startsWith("content://")) {
                        return true;
                    }
                }
                return false;
            case 5:
                return ct0.c((Uri) obj, ((rwc) this.b).a.c());
            default:
                return ((ioa) obj).Y == ((tf3) this.b).o();
        }
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        switch (this.a) {
            case 22:
                n4e n4eVar = (n4e) this.b;
                n4eVar.o = sn1Var;
                return "SettableFuture hashCode: " + n4eVar.hashCode();
            case 23:
                ((q4e) this.b).z0 = sn1Var;
                return "SurfaceOutputImpl close future complete";
            default:
                ((jhe) this.b).k.set(sn1Var);
                return "textureViewImpl_waitForNextFrame";
        }
    }
}
