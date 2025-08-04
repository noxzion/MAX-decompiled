package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.protocol.HTTP;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class t74 implements k75 {
    public static final int[] w0 = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final b2b x0 = new b2b(new i74(1));
    public static final b2b y0 = new b2b(new i74(2));
    public int Z;
    public boolean a;
    public int b;
    public int c;
    public e8c o;
    public s1e Y = new smc(9);
    public boolean X = true;

    @Override // defpackage.k75
    /* renamed from: a */
    public final synchronized e75[] mo0a() {
        return b(Uri.EMPTY, new HashMap());
    }

    @Override // defpackage.k75
    public final synchronized e75[] b(Uri uri, Map map) {
        e75[] e75VarArr;
        try {
            int[] iArr = w0;
            ArrayList arrayList = new ArrayList(21);
            List list = (List) map.get(HTTP.CONTENT_TYPE);
            int iX = n1g.x((list == null || list.isEmpty()) ? null : (String) list.get(0));
            if (iX != -1) {
                c(arrayList, iX);
            }
            int iY = n1g.y(uri);
            if (iY != -1 && iY != iX) {
                c(arrayList, iY);
            }
            for (int i = 0; i < 21; i++) {
                int i2 = iArr[i];
                if (i2 != iX && i2 != iY) {
                    c(arrayList, i2);
                }
            }
            e75VarArr = new e75[arrayList.size()];
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                e75 v1eVar = (e75) arrayList.get(i3);
                if (this.X && !(v1eVar.m() instanceof ny5) && !(v1eVar.m() instanceof q79) && !(v1eVar.m() instanceof mse) && !(v1eVar.m() instanceof xc0) && !(v1eVar.m() instanceof yw7)) {
                    v1eVar = new v1e(v1eVar, this.Y);
                }
                e75VarArr[i3] = v1eVar;
            }
        } catch (Throwable th) {
            throw th;
        }
        return e75VarArr;
    }

    public final void c(ArrayList arrayList, int i) {
        int i2 = 1;
        switch (i) {
            case 0:
                arrayList.add(new s3());
                break;
            case 1:
                arrayList.add(new w3());
                break;
            case 2:
                arrayList.add(new fc(this.a ? 1 : 0));
                break;
            case 3:
                arrayList.add(new ad(this.a ? 1 : 0));
                break;
            case 4:
                e75 e75VarY = x0.y(0);
                if (e75VarY == null) {
                    arrayList.add(new pi5());
                    break;
                } else {
                    arrayList.add(e75VarY);
                    break;
                }
            case 5:
                arrayList.add(new uo5());
                break;
            case 6:
                arrayList.add(new yw7(this.b | (this.X ? 0 : 2), this.Y));
                break;
            case 7:
                arrayList.add(new m79(this.a ? 1 : 0));
                break;
            case 8:
                arrayList.add(new ny5(this.X ? 0 : 32, this.Y));
                arrayList.add(new q79(this.c | (this.X ? 0 : 16), this.Y));
                break;
            case 9:
                arrayList.add(new gw9());
                break;
            case 10:
                arrayList.add(new vib());
                break;
            case 11:
                if (this.o == null) {
                    po5 po5Var = ws6.b;
                    this.o = e8c.X;
                }
                arrayList.add(new mse(1, !this.X ? 1 : 0, this.Y, new cke(0L), new cc4(this.o, i, i2)));
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                arrayList.add(new vef());
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                arrayList.add(new l94(this.Z));
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                e75 e75VarY2 = y0.y(new Object[0]);
                if (e75VarY2 != null) {
                    arrayList.add(e75VarY2);
                    break;
                }
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                arrayList.add(new xc0(!this.X ? 1 : 0, this.Y));
                break;
            case LangUtils.HASH_SEED /* 17 */:
                arrayList.add(new ro0(1));
                break;
            case 18:
                arrayList.add(new ad0(2));
                break;
            case 19:
                arrayList.add(new ro0(0));
                break;
            case 20:
                int i3 = this.c;
                if ((i3 & 2) == 0 && (i3 & 4) == 0) {
                    arrayList.add(new ad0(1));
                    break;
                }
                break;
            case 21:
                arrayList.add(new ad0(0));
                break;
        }
    }

    @Override // defpackage.k75
    public final void d(smc smcVar) {
        synchronized (this) {
            this.Y = smcVar;
        }
    }

    @Override // defpackage.k75
    public final void k(boolean z) {
        synchronized (this) {
            this.X = z;
        }
    }
}
