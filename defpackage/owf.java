package defpackage;

import android.os.Handler;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public final class owf implements nhc {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ owf(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.nhc
    public final void a(az3 az3Var, byte[] bArr, int i) {
        nxf nxfVar;
        switch (this.a) {
            case 0:
                ((Handler) ((km4) this.b).X).post(new nx4(this, az3Var, bArr, i, 5));
                break;
            case 1:
                b0d b0dVar = (b0d) this.b;
                gvf gvfVar = (gvf) b0dVar.o;
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                byteBufferWrap.get();
                byteBufferWrap.get();
                byteBufferWrap.getShort();
                int i2 = byteBufferWrap.getInt() & 268435455;
                byteBufferWrap.getInt();
                byteBufferWrap.getInt();
                String string = StandardCharsets.UTF_8.decode(byteBufferWrap.slice()).toString();
                gvfVar.r(i2);
                vs vsVar = new vs(gvfVar.r(i2), string);
                Iterator it = ((CopyOnWriteArrayList) b0dVar.X).iterator();
                while (it.hasNext()) {
                    ((ow0) it.next()).a.a2.o.onAsrDataPackage(vsVar);
                }
                break;
            case 2:
                ((dhc) this.b).f.post(new nx4(this, az3Var, bArr, i, 6));
                break;
            default:
                koc kocVar = (koc) this.b;
                if (!kocVar.f) {
                    qwf qwfVar = new qwf(bArr);
                    ge1 ge1VarR = kocVar.c.r(qwfVar.d);
                    if (ge1VarR != null) {
                        nxf nxfVar2 = null;
                        if (!kocVar.f) {
                            if (kocVar.a.get(ge1VarR) != null) {
                                nxfVar2 = (nxf) kocVar.a.get(ge1VarR);
                            } else {
                                if (kocVar.h == null ? true : kocVar.h.contains(ge1VarR)) {
                                    kocVar.a.put(ge1VarR, new nxf(kocVar.b, kocVar.i, new joc(kocVar, 0, ge1VarR)));
                                    nxfVar2 = (nxf) kocVar.a.get(ge1VarR);
                                }
                            }
                        }
                        if (nxfVar2 != null) {
                            nxfVar2.e.post(new jwf(nxfVar2, 3, qwfVar));
                        }
                        if (((qwfVar.a & 8) != 0) && (nxfVar = (nxf) kocVar.a.get(ge1VarR)) != null) {
                            nxfVar.a();
                            kocVar.a.remove(ge1VarR);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
