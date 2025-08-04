package defpackage;

import androidx.camera.video.internal.encoder.InvalidConfigException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class sr1 implements t26 {
    public final /* synthetic */ int a;

    public /* synthetic */ sr1(int i) {
        this.a = i;
    }

    @Override // defpackage.t26
    public final Object apply(Object obj) {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                return Boolean.TRUE;
            case 1:
                return null;
            case 2:
                return Boolean.valueOf(((List) obj).contains(Boolean.TRUE));
            case 3:
                int i = es1.g;
                return Boolean.FALSE;
            case 4:
                int i2 = gs1.h;
                return Boolean.FALSE;
            case 5:
                return new f4b((e4b) obj);
            case 6:
                zp6 zp6Var = bq6.A;
                return null;
            case 7:
                nl7 nl7Var = (nl7) obj;
                nl7Var.a();
                return nl7Var;
            case 8:
                nl7 nl7Var2 = (nl7) obj;
                nl7Var2.e = false;
                return nl7Var2;
            case 9:
                nl7 nl7Var3 = (nl7) obj;
                nl7Var3.g = true;
                nl7Var3.i = true;
                nl7Var3.h = true;
                return nl7Var3;
            case 10:
                nl7 nl7Var4 = (nl7) obj;
                nl7Var4.e = true;
                return nl7Var4;
            case 11:
                nl7 nl7Var5 = (nl7) obj;
                nl7Var5.e = false;
                nl7Var5.a();
                return nl7Var5;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                nl7 nl7Var6 = (nl7) obj;
                nl7Var6.a();
                nl7Var6.e = false;
                return nl7Var6;
            case 13:
                nl7 nl7Var7 = (nl7) obj;
                nl7Var7.e = false;
                nl7Var7.a();
                return nl7Var7;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                nl7 nl7Var8 = (nl7) obj;
                nl7Var8.a = true;
                nl7Var8.c = true;
                nl7Var8.b = false;
                return nl7Var8;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return null;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                try {
                    return s3f.a(r3f.Z1((ib0) obj), null);
                } catch (InvalidConfigException unused) {
                    return null;
                }
            default:
                List<ytf> list = (List) obj;
                if (list != null) {
                    arrayList = new ArrayList(q23.H(list, 10));
                    for (ytf ytfVar : list) {
                        List list2 = ytfVar.g;
                        arrayList.add(new dtf(UUID.fromString(ytfVar.a), ytfVar.b, ytfVar.c, (ArrayList) ytfVar.f, list2.isEmpty() ^ true ? (zy3) list2.get(0) : zy3.b, ytfVar.d, ytfVar.e));
                    }
                }
                return arrayList;
        }
    }
}
