package defpackage;

import android.opengl.GLES20;
import android.opengl.GLES30;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.List;

/* loaded from: classes.dex */
public final class e1c implements yxf {
    public int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public e1c(int i, int i2, float[] fArr, float[] fArr2) {
        this.f = IntBuffer.allocate(1);
        this.g = IntBuffer.allocate(2);
        this.a = i;
        this.b = i2;
        this.c = 2;
        this.e = 5;
        this.d = 4;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        floatBufferAsFloatBuffer.position(0);
        this.h = floatBufferAsFloatBuffer;
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(fArr2.length * 4);
        byteBufferAllocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer2 = byteBufferAllocateDirect2.asFloatBuffer();
        floatBufferAsFloatBuffer2.put(fArr2);
        floatBufferAsFloatBuffer2.position(0);
        this.i = floatBufferAsFloatBuffer2;
    }

    public static e1c c(e1c e1cVar, int i, pd pdVar, lac lacVar, int i2) {
        if ((i2 & 1) != 0) {
            i = e1cVar.b;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            pdVar = (pd) e1cVar.h;
        }
        pd pdVar2 = pdVar;
        if ((i2 & 4) != 0) {
            lacVar = (lac) e1cVar.i;
        }
        int i4 = e1cVar.c;
        int i5 = e1cVar.d;
        int i6 = e1cVar.e;
        return new e1c((y0c) e1cVar.f, (List) e1cVar.g, i3, pdVar2, lacVar, i4, i5, i6);
    }

    @Override // defpackage.yxf
    public void a() {
        FloatBuffer floatBuffer;
        IntBuffer intBuffer = (IntBuffer) this.f;
        if (intBuffer.get(0) == 0) {
            FloatBuffer floatBuffer2 = (FloatBuffer) this.h;
            if (floatBuffer2 == null || (floatBuffer = (FloatBuffer) this.i) == null) {
                return;
            }
            GLES30.glGenVertexArrays(1, intBuffer);
            IntBuffer intBuffer2 = (IntBuffer) this.g;
            GLES20.glGenBuffers(2, intBuffer2);
            GLES20.glBindBuffer(34962, intBuffer2.get(0));
            ek8.c("glBindBuffer");
            GLES20.glBufferData(34962, floatBuffer2.remaining() * 4, floatBuffer2, 35044);
            ek8.c("glBufferData");
            GLES20.glBindBuffer(34962, 0);
            ek8.c("glBindBuffer");
            GLES20.glBindBuffer(34962, intBuffer2.get(1));
            ek8.c("glBindBuffer");
            GLES20.glBufferData(34962, floatBuffer.remaining() * 4, floatBuffer, 35044);
            ek8.c("glBufferData");
            GLES20.glBindBuffer(34962, 0);
            ek8.c("glBindBuffer");
            GLES30.glBindVertexArray(intBuffer.get(0));
            ek8.c("glBindVertexArray");
            intBuffer2.rewind();
            GLES20.glBindBuffer(34962, intBuffer2.get(0));
            ek8.c("glBindBuffer");
            int i = this.c;
            GLES20.glVertexAttribPointer(this.a, i, 5126, false, i * 4, 0);
            ek8.c("glVertexAttribPointer");
            GLES20.glBindBuffer(34962, 0);
            ek8.c("glBindBuffer");
            intBuffer2.rewind();
            GLES20.glBindBuffer(34962, intBuffer2.get(1));
            ek8.c("glBindBuffer");
            GLES20.glVertexAttribPointer(this.b, 2, 5126, false, 8, 0);
            ek8.c("glVertexAttribPointer");
            GLES20.glBindBuffer(34962, 0);
            ek8.c("glBindBuffer");
            GLES30.glBindVertexArray(0);
            ek8.c("glBindVertexArray");
        }
        GLES30.glBindVertexArray(intBuffer.get(0));
        ek8.c("glBindVertexArray");
        int i2 = this.a;
        GLES20.glEnableVertexAttribArray(i2);
        ek8.c("glEnableVertexAttribArray");
        int i3 = this.b;
        GLES20.glEnableVertexAttribArray(i3);
        ek8.c("glEnableVertexAttribArray");
        GLES20.glDrawArrays(this.e, 0, this.d);
        ek8.c("glDrawArrays");
        GLES20.glDisableVertexAttribArray(i2);
        ek8.c("glDisableVertexAttribArray");
        GLES20.glDisableVertexAttribArray(i3);
        ek8.c("glDisableVertexAttribArray");
        GLES30.glBindVertexArray(0);
        ek8.c("glBindVertexArray");
    }

    @Override // defpackage.yxf
    public void b() {
        GLES20.glDeleteBuffers(2, (IntBuffer) this.g);
        ek8.c("glDeleteBuffers");
        GLES30.glDeleteVertexArrays(1, (IntBuffer) this.f);
        ek8.c("glDeleteVertexArrays");
    }

    public xbc d(lac lacVar) {
        List list = (List) this.g;
        int size = list.size();
        int i = this.b;
        if (i >= size) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.a++;
        pd pdVar = (pd) this.h;
        if (pdVar != null) {
            sm6 sm6Var = lacVar.b;
            sm6 sm6Var2 = ((n15) pdVar.X).h.a;
            if (sm6Var.f != sm6Var2.f || !hhd.f(sm6Var.e, sm6Var2.e)) {
                throw new IllegalStateException(("network interceptor " + ((kz6) list.get(i - 1)) + " must retain the same host and port").toString());
            }
            if (this.a != 1) {
                throw new IllegalStateException(("network interceptor " + ((kz6) list.get(i - 1)) + " must call proceed() exactly once").toString());
            }
        }
        int i2 = i + 1;
        e1c e1cVarC = c(this, i2, null, lacVar, 58);
        kz6 kz6Var = (kz6) list.get(i);
        xbc xbcVarA = kz6Var.a(e1cVarC);
        if (xbcVarA == null) {
            throw new NullPointerException("interceptor " + kz6Var + " returned null");
        }
        if (pdVar != null && i2 < list.size() && e1cVarC.a != 1) {
            throw new IllegalStateException(("network interceptor " + kz6Var + " must call proceed() exactly once").toString());
        }
        if (xbcVarA.Z != null) {
            return xbcVarA;
        }
        throw new IllegalStateException(("interceptor " + kz6Var + " returned a response with no body").toString());
    }

    public e1c(y0c y0cVar, List list, int i, pd pdVar, lac lacVar, int i2, int i3, int i4) {
        this.f = y0cVar;
        this.g = list;
        this.b = i;
        this.h = pdVar;
        this.i = lacVar;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }
}
