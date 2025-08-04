package defpackage;

import com.google.firebase.encoders.EncodingException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class thb implements js9 {
    public static final Charset f = Charset.forName("UTF-8");
    public static final cc5 g = new cc5("key", hr1.p(hr1.n(shb.class, new mx(1))));
    public static final cc5 h = new cc5("value", hr1.p(hr1.n(shb.class, new mx(2))));
    public static final u57 i = new u57(1);
    public OutputStream a;
    public final Map b;
    public final Map c;
    public final is9 d;
    public final uhb e = new uhb(this);

    public thb(ByteArrayOutputStream byteArrayOutputStream, Map map, Map map2, is9 is9Var) {
        this.a = byteArrayOutputStream;
        this.b = map;
        this.c = map2;
        this.d = is9Var;
    }

    public static int g(cc5 cc5Var) {
        shb shbVar = (shb) ((Annotation) cc5Var.b.get(shb.class));
        if (shbVar != null) {
            return ((mx) shbVar).a;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    @Override // defpackage.js9
    public final js9 a(cc5 cc5Var, Object obj) {
        c(cc5Var, obj, true);
        return this;
    }

    public final void b(cc5 cc5Var, int i2, boolean z) {
        if (z && i2 == 0) {
            return;
        }
        shb shbVar = (shb) ((Annotation) cc5Var.b.get(shb.class));
        if (shbVar == null) {
            throw new EncodingException("Field has no @Protobuf config");
        }
        h(((mx) shbVar).a << 3);
        h(i2);
    }

    public final void c(cc5 cc5Var, Object obj, boolean z) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return;
            }
            h((g(cc5Var) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f);
            h(bytes.length);
            this.a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                c(cc5Var, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                f(i, cc5Var, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (z && dDoubleValue == 0.0d) {
                return;
            }
            h((g(cc5Var) << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(dDoubleValue).array());
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z && fFloatValue == 0.0f) {
                return;
            }
            h((g(cc5Var) << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            long jLongValue = ((Number) obj).longValue();
            if (z && jLongValue == 0) {
                return;
            }
            shb shbVar = (shb) ((Annotation) cc5Var.b.get(shb.class));
            if (shbVar == null) {
                throw new EncodingException("Field has no @Protobuf config");
            }
            h(((mx) shbVar).a << 3);
            i(jLongValue);
            return;
        }
        if (obj instanceof Boolean) {
            b(cc5Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z && bArr.length == 0) {
                return;
            }
            h((g(cc5Var) << 3) | 2);
            h(bArr.length);
            this.a.write(bArr);
            return;
        }
        is9 is9Var = (is9) this.b.get(obj.getClass());
        if (is9Var != null) {
            f(is9Var, cc5Var, obj, z);
            return;
        }
        wze wzeVar = (wze) this.c.get(obj.getClass());
        if (wzeVar != null) {
            uhb uhbVar = this.e;
            uhbVar.a = false;
            uhbVar.c = cc5Var;
            uhbVar.b = z;
            wzeVar.a(obj, uhbVar);
            return;
        }
        if (obj instanceof phb) {
            b(cc5Var, ((phb) obj).a(), true);
        } else if (obj instanceof Enum) {
            b(cc5Var, ((Enum) obj).ordinal(), true);
        } else {
            f(this.d, cc5Var, obj, z);
        }
    }

    @Override // defpackage.js9
    public final js9 d(cc5 cc5Var, int i2) {
        b(cc5Var, i2, true);
        return this;
    }

    @Override // defpackage.js9
    public final js9 e(cc5 cc5Var, long j) throws IOException {
        if (j != 0) {
            shb shbVar = (shb) ((Annotation) cc5Var.b.get(shb.class));
            if (shbVar == null) {
                throw new EncodingException("Field has no @Protobuf config");
            }
            h(((mx) shbVar).a << 3);
            i(j);
        }
        return this;
    }

    public final void f(is9 is9Var, cc5 cc5Var, Object obj, boolean z) throws IOException {
        bb7 bb7Var = new bb7();
        bb7Var.a = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = bb7Var;
            try {
                is9Var.a(obj, this);
                this.a = outputStream;
                long j = bb7Var.a;
                bb7Var.close();
                if (z && j == 0) {
                    return;
                }
                h((g(cc5Var) << 3) | 2);
                i(j);
                is9Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                bb7Var.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void h(int i2) throws IOException {
        while ((i2 & (-128)) != 0) {
            this.a.write((i2 & 127) | 128);
            i2 >>>= 7;
        }
        this.a.write(i2 & 127);
    }

    public final void i(long j) throws IOException {
        while (((-128) & j) != 0) {
            this.a.write((((int) j) & 127) | 128);
            j >>>= 7;
        }
        this.a.write(((int) j) & 127);
    }
}
