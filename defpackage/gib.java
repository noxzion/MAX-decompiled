package defpackage;

import com.google.protobuf.nano.CodedOutputByteBufferNano$OutOfSpaceException;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.webrtc.EglBase;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class gib extends gr8 {
    public eib[] a;
    public String b;
    public long c;
    public long d;
    public long e;
    public fib[] f;
    public Protos.Attaches g;
    public long h;
    public Protos.MessageElements i;
    public boolean j;
    public long k;

    public gib() {
        if (eib.o == null) {
            synchronized (tz6.b) {
                try {
                    if (eib.o == null) {
                        eib.o = new eib[0];
                    }
                } finally {
                }
            }
        }
        this.a = eib.o;
        this.b = "";
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        if (fib.e == null) {
            synchronized (tz6.b) {
                try {
                    if (fib.e == null) {
                        fib.e = new fib[0];
                    }
                } finally {
                }
            }
        }
        this.f = fib.e;
        this.g = null;
        this.h = 0L;
        this.i = null;
        this.j = false;
        this.k = 0L;
        this.cachedSize = -1;
    }

    @Override // defpackage.gr8
    public final int computeSerializedSize() {
        int iA;
        eib[] eibVarArr = this.a;
        int i = 0;
        if (eibVarArr != null && eibVarArr.length > 0) {
            int i2 = 0;
            iA = 0;
            while (true) {
                eib[] eibVarArr2 = this.a;
                if (i2 >= eibVarArr2.length) {
                    break;
                }
                eib eibVar = eibVarArr2[i2];
                if (eibVar != null) {
                    iA += o13.i(1, eibVar);
                }
                i2++;
            }
        } else {
            iA = 0;
        }
        if (!this.b.equals("")) {
            iA += o13.l(2, this.b);
        }
        long j = this.c;
        if (j != 0) {
            iA += o13.h(3, j);
        }
        long j2 = this.d;
        if (j2 != 0) {
            iA += o13.h(4, j2);
        }
        long j3 = this.e;
        if (j3 != 0) {
            iA += o13.h(5, j3);
        }
        fib[] fibVarArr = this.f;
        if (fibVarArr != null && fibVarArr.length > 0) {
            while (true) {
                fib[] fibVarArr2 = this.f;
                if (i >= fibVarArr2.length) {
                    break;
                }
                fib fibVar = fibVarArr2[i];
                if (fibVar != null) {
                    iA = o13.i(6, fibVar) + iA;
                }
                i++;
            }
        }
        Protos.Attaches attaches = this.g;
        if (attaches != null) {
            iA += o13.i(7, attaches);
        }
        long j4 = this.h;
        if (j4 != 0) {
            iA += o13.h(8, j4);
        }
        Protos.MessageElements messageElements = this.i;
        if (messageElements != null) {
            iA += o13.i(9, messageElements);
        }
        if (this.j) {
            iA += o13.a(10);
        }
        long j5 = this.k;
        return j5 != 0 ? iA + o13.h(11, j5) : iA;
    }

    @Override // defpackage.gr8
    public final gr8 mergeFrom(n13 n13Var) throws InvalidProtocolBufferNanoException {
        while (true) {
            int iS = n13Var.s();
            switch (iS) {
                case 0:
                    break;
                case 10:
                    int iZ = iu7.z(n13Var, 10);
                    eib[] eibVarArr = this.a;
                    int length = eibVarArr == null ? 0 : eibVarArr.length;
                    int i = iZ + length;
                    eib[] eibVarArr2 = new eib[i];
                    if (length != 0) {
                        System.arraycopy(eibVarArr, 0, eibVarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        eib eibVar = new eib();
                        eibVarArr2[length] = eibVar;
                        n13Var.j(eibVar);
                        n13Var.s();
                        length++;
                    }
                    eib eibVar2 = new eib();
                    eibVarArr2[length] = eibVar2;
                    n13Var.j(eibVar2);
                    this.a = eibVarArr2;
                    break;
                case 18:
                    this.b = n13Var.r();
                    break;
                case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                    this.c = n13Var.q();
                    break;
                case 32:
                    this.d = n13Var.q();
                    break;
                case SavedMessagesIconDrawable.SMALL_SIZE /* 40 */:
                    this.e = n13Var.q();
                    break;
                case 50:
                    int iZ2 = iu7.z(n13Var, 50);
                    fib[] fibVarArr = this.f;
                    int length2 = fibVarArr == null ? 0 : fibVarArr.length;
                    int i2 = iZ2 + length2;
                    fib[] fibVarArr2 = new fib[i2];
                    if (length2 != 0) {
                        System.arraycopy(fibVarArr, 0, fibVarArr2, 0, length2);
                    }
                    while (length2 < i2 - 1) {
                        fib fibVar = new fib();
                        fibVarArr2[length2] = fibVar;
                        n13Var.j(fibVar);
                        n13Var.s();
                        length2++;
                    }
                    fib fibVar2 = new fib();
                    fibVarArr2[length2] = fibVar2;
                    n13Var.j(fibVar2);
                    this.f = fibVarArr2;
                    break;
                case 58:
                    if (this.g == null) {
                        this.g = new Protos.Attaches();
                    }
                    n13Var.j(this.g);
                    break;
                case EglBase.EGL_OPENGL_ES3_BIT /* 64 */:
                    this.h = n13Var.q();
                    break;
                case 74:
                    if (this.i == null) {
                        this.i = new Protos.MessageElements();
                    }
                    n13Var.j(this.i);
                    break;
                case 80:
                    this.j = n13Var.f();
                    break;
                case 88:
                    this.k = n13Var.q();
                    break;
                default:
                    if (!n13Var.u(iS)) {
                        break;
                    } else {
                        break;
                    }
            }
        }
        return this;
    }

    @Override // defpackage.gr8
    public final void writeTo(o13 o13Var) throws CodedOutputByteBufferNano$OutOfSpaceException {
        eib[] eibVarArr = this.a;
        int i = 0;
        if (eibVarArr != null && eibVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                eib[] eibVarArr2 = this.a;
                if (i2 >= eibVarArr2.length) {
                    break;
                }
                eib eibVar = eibVarArr2[i2];
                if (eibVar != null) {
                    o13Var.y(1, eibVar);
                }
                i2++;
            }
        }
        if (!this.b.equals("")) {
            o13Var.E(2, this.b);
        }
        long j = this.c;
        if (j != 0) {
            o13Var.x(3, j);
        }
        long j2 = this.d;
        if (j2 != 0) {
            o13Var.x(4, j2);
        }
        long j3 = this.e;
        if (j3 != 0) {
            o13Var.x(5, j3);
        }
        fib[] fibVarArr = this.f;
        if (fibVarArr != null && fibVarArr.length > 0) {
            while (true) {
                fib[] fibVarArr2 = this.f;
                if (i >= fibVarArr2.length) {
                    break;
                }
                fib fibVar = fibVarArr2[i];
                if (fibVar != null) {
                    o13Var.y(6, fibVar);
                }
                i++;
            }
        }
        Protos.Attaches attaches = this.g;
        if (attaches != null) {
            o13Var.y(7, attaches);
        }
        long j4 = this.h;
        if (j4 != 0) {
            o13Var.x(8, j4);
        }
        Protos.MessageElements messageElements = this.i;
        if (messageElements != null) {
            o13Var.y(9, messageElements);
        }
        boolean z = this.j;
        if (z) {
            o13Var.r(10, z);
        }
        long j5 = this.k;
        if (j5 != 0) {
            o13Var.x(11, j5);
        }
    }
}
