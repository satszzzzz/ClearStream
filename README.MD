./mvnw -q test # compile everything and run the unit tests./mvnw -q package # build every services/*
/target/app.jar./mvnw -q -pl services/margin-engine -am package # one service plus commondocker run --rm -p 4222:4222
nats:2.10-alpine -js # local NATS with JetStream enabledNATS_URL=nats://localhost:4222 java -jar
services/trade-matcher/target/app.jar
clearstream/|-- pom.xml parent POM: module list, versions, plugin config|-- Dockerfile one multi-stage build for all
seven services|-- .dockerignore|-- mvnw, mvnw.cmd, .mvn/ Maven wrapper (build without installing Maven)|-- common/
shared library: TickStream common + new classes| |--
pom.xml| `-- src/main/java/dev/tickstream/common/| |-- Env, Clock, Json, Log, ParseException .java (TickStream)| |-- Members.java (new, 2.4)| |-- LiveLegs.java (new, 2.5)| |-- runtime/ Bus, ServiceContext, AdminServer, (TickStream)| | | LatencyStat, metrics classes| | `--
Journal.java (new,
2.6)| `-- wire/ Bytes.java, Subjects.java (TickStream)| |-- MsgType.java (TickStream + 2 constants, 2.1)| |-- SwapTrade.java (new, 2.2)| `--
Curve.java (new, 2.3)|-- services/| |-- trade-simulator/| | |--
pom.xml| | `-- src/main/java/dev/clearstream/simulator/TradeSimulator.java| |-- trade-matcher/| | |-- pom.xml| | |-- src/main/java/dev/clearstream/matcher/TradeMatcher.java| | `--
src/test/java/dev/clearstream/matcher/TradeMatcherTest.java| |-- clearing-engine/| | |--
pom.xml| | `-- src/main/java/dev/clearstream/clearing/ClearingEngine.java| |-- curve-service/| | |-- pom.xml| | |-- src/main/java/dev/clearstream/curve/CurveService.java| | `--
src/test/java/dev/clearstream/curve/CurveServiceTest.java| |-- margin-engine/| | |-- pom.xml| | |--
src/main/java/dev/clearstream/margin/MarginEngine.java| | |--
src/main/java/dev/clearstream/margin/Pricer.java| | `-- src/test/java/dev/clearstream/margin/PricerTest.java| |-- member-gateway/| | |-- pom.xml| | |-- src/main/java/dev/clearstream/gateway/MemberGateway.java| | `--
src/main/resources/static/index.html| `-- trade-archive/ optional Kafka bridge (Service 7)| |-- pom.xml| `--
src/main/java/dev/clearstream/archive/TradeArchive.java|-- benchmarks/ JMH micro-benchmarks (built locally, never
deployed)| |-- pom.xml| `-- src/main/java/dev/clearstream/| |-- margin/PricerBench.java| `--
curve/CurveBench.java`-- deploy/ |-- helm/clearstream/ | |-- Chart.yaml, values.yaml, values-aws.yaml | `-- templates/ _
helpers.tpl, services.yaml, nats.yaml, kafka.yaml `-- terraform/ `-- versions.tf, variables.tf, main.tf, outputs.tf
