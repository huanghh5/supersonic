FROM eclipse-temurin:21-jre

WORKDIR /usr/src/app

ARG SUPERSONIC_VERSION

# Copy and extract backend tar.gz inside Docker (avoids Windows tar issues)
COPY launchers/standalone/target/launchers-standalone-${SUPERSONIC_VERSION}-bin.tar.gz /tmp/
RUN mkdir -p /usr/src/app/supersonic-standalone-${SUPERSONIC_VERSION} && \
    tar xzf /tmp/launchers-standalone-${SUPERSONIC_VERSION}-bin.tar.gz \
        -C /usr/src/app/supersonic-standalone-${SUPERSONIC_VERSION} \
        --strip-components=1 && \
    rm /tmp/launchers-standalone-${SUPERSONIC_VERSION}-bin.tar.gz

# Remove old webapp from backend build, then extract fresh webapp
RUN rm -rf /usr/src/app/supersonic-standalone-${SUPERSONIC_VERSION}/conf/webapp
COPY webapp/supersonic-webapp.tar.gz /tmp/
RUN cd /usr/src/app/supersonic-standalone-${SUPERSONIC_VERSION}/conf && \
    tar xzf /tmp/supersonic-webapp.tar.gz && \
    mv supersonic-webapp webapp && \
    echo '{"env": ""}' > webapp/supersonic.config.json && \
    rm /tmp/supersonic-webapp.tar.gz

RUN ln -s /usr/src/app/supersonic-standalone-${SUPERSONIC_VERSION} \
    /usr/src/app/supersonic-standalone-latest

WORKDIR /usr/src/app/supersonic-standalone-${SUPERSONIC_VERSION}

# Fix line endings, set permissions, and configure JAVA_HOME
RUN sed -i 's/\r$//' bin/*.sh && \
    chmod +x bin/*.sh && \
    echo 'export JAVA_HOME=/opt/java/openjdk' >> bin/supersonic-env.sh

EXPOSE 9080

CMD ["bash", "-c", "bin/supersonic-daemon.sh restart standalone ${S2_DB_TYPE} && tail -f /dev/null"]
