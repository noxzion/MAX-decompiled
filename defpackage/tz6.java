package defpackage;

import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Map;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public abstract class tz6 {
    public static final Charset a = Charset.forName("UTF-8");
    public static final Object b;

    static {
        Charset.forName("ISO-8859-1");
        b = new Object();
    }

    public static int a(Map map, int i, int i2, int i3) {
        int iM = o13.m(i);
        int iJ = 0;
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key == null || value == null) {
                throw new IllegalStateException("keys and values in maps cannot be null");
            }
            int iD = o13.d(2, i3, value) + o13.d(1, i2, key);
            iJ += o13.j(iD) + iM + iD;
        }
        return iJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [gr8] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.Serializable] */
    public static final Map b(n13 n13Var, Map map, mt7 mt7Var, int i, int i2, gr8 gr8Var, int i3, int i4) throws InvalidProtocolBufferNanoException {
        Map mapM = mt7Var.m(map);
        int iE = n13Var.e(n13Var.p());
        Serializable serializableC = null;
        while (true) {
            int iS = n13Var.s();
            if (iS == 0) {
                break;
            }
            if (iS == i3) {
                serializableC = n13Var.k(i);
            } else if (iS == i4) {
                if (i2 == 11) {
                    n13Var.j(gr8Var);
                } else {
                    gr8Var = n13Var.k(i2);
                }
            } else if (!n13Var.u(iS)) {
                break;
            }
        }
        n13Var.a(0);
        n13Var.d(iE);
        if (serializableC == null) {
            serializableC = c(i);
        }
        if (gr8Var == 0) {
            gr8Var = c(i2);
        }
        mapM.put(serializableC, gr8Var);
        return mapM;
    }

    /* JADX WARN: Type inference failed for: r3v9, types: [byte[], java.io.Serializable] */
    public static Serializable c(int i) {
        switch (i) {
            case 1:
                return Double.valueOf(0.0d);
            case 2:
                return Float.valueOf(0.0f);
            case 3:
            case 4:
            case 6:
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
            case 18:
                return 0L;
            case 5:
            case 7:
            case 13:
            case Protos.Attaches.Attach.LOCATION /* 14 */:
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
            case LangUtils.HASH_SEED /* 17 */:
                return 0;
            case 8:
                return Boolean.FALSE;
            case 9:
                return "";
            case 10:
            case 11:
            default:
                throw new IllegalArgumentException(rf0.f(i, "Type: ", " is not a primitive type."));
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return iu7.o;
        }
    }

    public static void d(o13 o13Var, Map map, int i, int i2, int i3) throws IOException {
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key == null || value == null) {
                throw new IllegalStateException("keys and values in maps cannot be null");
            }
            int iD = o13.d(2, i3, value) + o13.d(1, i2, key);
            o13Var.F(i, 2);
            o13Var.C(iD);
            o13Var.u(1, i2, key);
            o13Var.u(2, i3, value);
        }
    }
}
