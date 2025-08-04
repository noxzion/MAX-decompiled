package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class bhc {
    public final /* synthetic */ int a;
    public final ahc b;
    public fhc c;
    public rg4 d;
    public final long e;
    public final long f;
    public final float g;
    public final float h;

    public bhc(ahc ahcVar) {
        this.a = 0;
        this.c = null;
        this.d = null;
        this.e = TimeUnit.MILLISECONDS.toMillis(200L);
        this.f = TimeUnit.SECONDS.toMillis(4L);
        this.g = 2.0f;
        this.h = 0.1f;
        this.b = ahcVar;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "RtcCommandConfig{command=" + this.b + ", sentListener=null, successListener=" + this.c + ", errorListener=" + this.d + ", maxRetryCount=0, minRetryTimeoutMs=" + this.e + ", maxRetryTimeoutMs=" + this.f + ", retryBackoffFactor=" + this.g + ", retryBackoffJitter=" + this.h + '}';
            default:
                return super.toString();
        }
    }

    public bhc(bhc bhcVar) {
        this.a = 1;
        ahc ahcVar = bhcVar.b;
        if (ahcVar != null) {
            long j = bhcVar.e;
            if (j >= 0) {
                long j2 = bhcVar.f;
                if (j2 >= 0) {
                    float f = bhcVar.g;
                    if (f >= 0.0f) {
                        float f2 = bhcVar.h;
                        if (f2 >= 0.0f) {
                            this.b = ahcVar;
                            this.c = bhcVar.c;
                            this.d = bhcVar.d;
                            this.e = j;
                            this.f = j2;
                            this.g = f;
                            this.h = f2;
                            return;
                        }
                        throw new IllegalArgumentException("Illegal 'retryBackoffJitter' value: " + f2);
                    }
                    throw new IllegalArgumentException("Illegal 'retryBackoffFactor' value: " + f);
                }
                throw new IllegalArgumentException(us8.i(j2, "Illegal 'maxRetryTimeoutMs' value: "));
            }
            throw new IllegalArgumentException(us8.i(j, "Illegal 'minRetryTimeoutMs' value: "));
        }
        throw new IllegalArgumentException("Illegal 'command' value: null");
    }
}
