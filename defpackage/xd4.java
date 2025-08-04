package defpackage;

import android.content.Context;
import java.util.Arrays;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import ru.ok.messages.video.fetcher.FetcherException;

/* loaded from: classes.dex */
public final /* synthetic */ class xd4 implements be4, bid {
    public final /* synthetic */ long X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ long o;

    public /* synthetic */ xd4(Object obj, Object obj2, long j, long j2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.o = j;
        this.X = j2;
        this.Y = obj3;
    }

    @Override // defpackage.be4
    public ScheduledFuture b(c9 c9Var) {
        switch (this.a) {
            case 0:
                ae4 ae4Var = (ae4) this.b;
                ae4Var.getClass();
                return ae4Var.b.scheduleAtFixedRate(new yd4(ae4Var, (Runnable) this.c, c9Var, 0), this.o, this.X, (TimeUnit) this.Y);
            default:
                ae4 ae4Var2 = (ae4) this.b;
                ae4Var2.getClass();
                return ae4Var2.b.scheduleWithFixedDelay(new yd4(ae4Var2, (Runnable) this.c, c9Var, 2), this.o, this.X, (TimeUnit) this.Y);
        }
    }

    @Override // defpackage.bid
    public void j(ihd ihdVar) {
        Object vy6Var;
        l8f l8fVar = (l8f) this.b;
        l8fVar.getClass();
        o10 o10Var = (o10) this.c;
        boolean zI = o10Var.i();
        boolean zL = ete.L(o10Var);
        String strB = l8fVar.b(o10Var);
        boolean zP = r1g.p(strB);
        Context context = l8fVar.b;
        if (!zP) {
            vy6Var = new tl7(context, strB);
        } else if (zI || zL) {
            n10 n10Var = o10Var.d;
            if (zI && r1g.p(n10Var.h)) {
                udd.q("VideoRipper", "buildFetcher: video from ok");
                vy6Var = new zz6(l8fVar.j, l8fVar.i, l8fVar.e, l8fVar.k, l8fVar.h, n10Var.a, this.o, this.X, n10Var.m);
                l8fVar = l8fVar;
            } else if (zL) {
                udd.q("VideoRipper", "buildFetcher: video file");
                l8fVar = l8fVar;
                vy6Var = new jg5(l8fVar.h, l8fVar.f, l8fVar.i, o10Var.j.a);
            } else {
                l8fVar = l8fVar;
                String str = n10Var.h;
                if (pvf.b(str)) {
                    udd.q("VideoRipper", "buildFetcher: youtube video");
                    vy6Var = new pvf(context, str);
                } else {
                    String strB2 = xcf.b(str);
                    if (r1g.p(strB2)) {
                        String strB3 = vy6.b(str);
                        if (r1g.p(strB3)) {
                            udd.R("VideoRipper", null, "buildFetcher: unknown type! null", Arrays.copyOf(new Object[0], 0));
                            vy6Var = null;
                        } else {
                            udd.q("VideoRipper", "buildFetcher: instagram");
                            vy6Var = new vy6(strB3);
                        }
                    } else {
                        udd.q("VideoRipper", "buildFetcher: vimeo");
                        vy6Var = new xcf(strB2);
                    }
                }
            }
        } else {
            vy6Var = null;
        }
        if (vy6Var != null) {
            if (ihdVar.h()) {
                return;
            }
            ihdVar.a(vy6Var);
            return;
        }
        if (o10Var.w == c10.b) {
            if (ihdVar.h()) {
                return;
            }
            ihdVar.onError(new FetcherException(9, "video is processing"));
        } else {
            bd bdVar = (bd) l8fVar.c.get();
            if (bdVar != null) {
                bdVar.g("ACTION_VIDEO_FETCH_UNSUPPORTED", ((n10) this.Y).h);
            }
            if (ihdVar.h()) {
                return;
            }
            ihdVar.onError(new FetcherException(3, "Unsupported video hosting"));
        }
    }
}
