package defpackage;

import java.util.Map;
import org.webrtc.MediaStreamTrack;

/* loaded from: classes.dex */
public final class ik7 extends mrd {
    public final /* synthetic */ int Y = 2;
    public final /* synthetic */ c5b Z;
    public final /* synthetic */ z4b w0;
    public final /* synthetic */ Object x0;
    public final /* synthetic */ y4b y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik7(ah0 ah0Var, c5b c5bVar, z4b z4bVar, bie bieVar) {
        super(ah0Var, c5bVar, z4bVar, "BackgroundThreadHandoffProducer");
        this.x0 = ah0Var;
        this.Z = c5bVar;
        this.w0 = z4bVar;
        this.y0 = bieVar;
    }

    private final void h(Object obj) {
    }

    @Override // defpackage.mrd
    public final void b(Object obj) {
        switch (this.Y) {
            case 0:
                ax4.d((ax4) obj);
                break;
            case 1:
                e13.S((e13) obj);
                break;
        }
    }

    @Override // defpackage.mrd
    public Map c(Object obj) {
        switch (this.Y) {
            case 1:
                return at6.a("createdThumbnail", String.valueOf(((e13) obj) != null));
            default:
                return super.c(obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.mrd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ik7.d():java.lang.Object");
    }

    @Override // defpackage.mrd
    public void f(Exception exc) {
        switch (this.Y) {
            case 1:
                super.f(exc);
                c5b c5bVar = this.Z;
                z4b z4bVar = this.w0;
                c5bVar.e(z4bVar, "VideoThumbnailProducer", false);
                ((ji0) z4bVar).h("local", MediaStreamTrack.VIDEO_TRACK_KIND);
                break;
            default:
                super.f(exc);
                break;
        }
    }

    @Override // defpackage.mrd
    public void g(Object obj) {
        switch (this.Y) {
            case 1:
                e13 e13Var = (e13) obj;
                super.g(e13Var);
                boolean z = e13Var != null;
                c5b c5bVar = this.Z;
                z4b z4bVar = this.w0;
                c5bVar.e(z4bVar, "VideoThumbnailProducer", z);
                ((ji0) z4bVar).h("local", MediaStreamTrack.VIDEO_TRACK_KIND);
                break;
            case 2:
                c5b c5bVar2 = this.Z;
                z4b z4bVar2 = this.w0;
                c5bVar2.a(z4bVar2, "BackgroundThreadHandoffProducer", null);
                ((bie) this.y0).b.a((ah0) this.x0, z4bVar2);
                break;
            default:
                super.g(obj);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik7(jk7 jk7Var, ah0 ah0Var, c5b c5bVar, z4b z4bVar, String str, tr6 tr6Var, c5b c5bVar2, z4b z4bVar2) {
        super(ah0Var, c5bVar, z4bVar, str);
        this.y0 = jk7Var;
        this.x0 = tr6Var;
        this.Z = c5bVar2;
        this.w0 = z4bVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik7(sl7 sl7Var, ah0 ah0Var, c5b c5bVar, z4b z4bVar, c5b c5bVar2, z4b z4bVar2, tr6 tr6Var) {
        super(ah0Var, c5bVar, z4bVar, "VideoThumbnailProducer");
        this.y0 = sl7Var;
        this.Z = c5bVar2;
        this.w0 = z4bVar2;
        this.x0 = tr6Var;
    }
}
