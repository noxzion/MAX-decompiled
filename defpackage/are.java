package defpackage;

import com.google.firebase.datatransport.TransportRegistrar;
import java.io.File;
import java.util.List;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.messages.video.widgets.VideoPlayerSeekBarPreview;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class are implements bre, i83, j75, k75, of3, v1b, j26 {
    public final /* synthetic */ int a;

    public /* synthetic */ are(int i) {
        this.a = i;
    }

    @Override // defpackage.j75
    public d75[] a() {
        switch (this.a) {
            case 5:
                return new d75[]{new lse()};
            default:
                return new d75[]{new uef()};
        }
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        g10 g10Var = g10.o;
        switch (this.a) {
            case 7:
                udd.s("ewe", "clear: failed to clear uploads repository", (Throwable) obj);
                break;
            case 8:
                udd.p("ewe", "getUploadFromRepository: found upload in cache, upload=%s", (wve) obj);
                break;
            case 9:
                udd.s("ewe", "getUploadFromRepository: failed to get upload from cache", (Throwable) obj);
                break;
            case 11:
                ((m00) obj).i = g10Var;
                break;
            case 19:
                udd.s("j3f", "clear: failed", (Throwable) obj);
                break;
            case 20:
                udd.p("j3f", "convertObs: progress %f", (Float) obj);
                break;
            case 21:
                udd.p("j3f", "convertVideo: loaded from storage = %s", (z2f) obj);
                break;
            case 25:
                m00 m00Var = (m00) obj;
                if (m00Var.c().g || !r1g.p(m00Var.c().h)) {
                    g10Var = g10.a;
                }
                m00Var.i = g10Var;
                break;
            default:
                int i = VideoPlayerSeekBarPreview.I0;
                break;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 13:
                ((i22) obj).b.f0.getClass();
                return hw4.a;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new File((String) obj);
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                yxe yxeVar = (yxe) obj;
                yxeVar.getClass();
                return new y63(2, new g74(14, yxeVar));
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return js.z((gwe) obj);
            case LangUtils.HASH_SEED /* 17 */:
                List list = (List) obj;
                return list.isEmpty() ? hx7.a : ax7.e(list);
            case 18:
                return ((OneMeRoomDatabase) obj).T();
            case 19:
            case 20:
            case 21:
            default:
                return ((kj0) obj).a();
            case 22:
                e3f e3fVar = (e3f) obj;
                e3fVar.getClass();
                return new y63(2, new g74(15, e3fVar));
            case 23:
                c3f c3fVar = (c3f) obj;
                a3f a3fVar = null;
                if (c3fVar == null) {
                    return null;
                }
                e06 e06Var = new e06();
                b3f b3fVar = c3fVar.a;
                if (b3fVar != null) {
                    l10 l10Var = new l10(1);
                    l10Var.a = b3fVar.b;
                    l10Var.b = b3fVar.c;
                    l10Var.c = b3fVar.d;
                    l10Var.d = b3fVar.e;
                    f3f f3fVar = new f3f(l10Var);
                    f2b f2bVar = new f2b(13);
                    f2bVar.b = b3fVar.a;
                    f2bVar.c = f3fVar;
                    a3fVar = new a3f(f2bVar);
                }
                e06Var.b = a3fVar;
                e06Var.c = c3fVar.c;
                e06Var.o = c3fVar.d;
                e06Var.a = c3fVar.b;
                return new z2f(e06Var);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return ((OneMeRoomDatabase) obj).U();
        }
    }

    @Override // defpackage.bre
    public void c(zqe zqeVar, cre creVar, boolean z) {
        switch (this.a) {
            case 0:
                zqeVar.b();
                break;
            default:
                zqeVar.f();
                break;
        }
    }

    @Override // defpackage.i83
    public Object h(uwb uwbVar) {
        switch (this.a) {
            case 2:
                return TransportRegistrar.lambda$getComponents$0(uwbVar);
            case 3:
                return TransportRegistrar.lambda$getComponents$1(uwbVar);
            default:
                return TransportRegistrar.lambda$getComponents$2(uwbVar);
        }
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        switch (this.a) {
            case 10:
                return ((wve) obj).a();
            default:
                return ((i22) obj).b.f0 != null;
        }
    }

    @Override // defpackage.k75
    /* renamed from: a, reason: collision with other method in class */
    public e75[] mo0a() {
        int i = 0;
        int i2 = 1;
        switch (this.a) {
            case 6:
                hk9 hk9Var = s1e.W;
                cke ckeVar = new cke(0L);
                po5 po5Var = ws6.b;
                return new e75[]{new mse(1, 1, hk9Var, ckeVar, new cc4(e8c.X, i, i2))};
            default:
                return new e75[]{new vef()};
        }
    }
}
