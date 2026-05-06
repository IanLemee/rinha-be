//package com.ian.rinha_backend_java_ann.service;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Random;
//import java.util.concurrent.ThreadLocalRandom;
//import java.util.concurrent.atomic.AtomicReferenceArray;
//
//public class HNSWImlp<TItem> {
//    private static final int M = 16;
//    private static final double LEVEL_LAMBDA = 1.0 / Math.log(M);
//    private static final int MAX_M = M;
//    private static final int MAX_M_0 = M * 2;
//    private int nodeCount = 0;
//    private Node<TItem> entryPoint;
//
//    private final List<Node<TItem>> NODES = new ArrayList<>(3_000_000);
//
//
//    public void add(TItem item) {
//        int randomLlv = assingLevel();
//        List<Integer>[] connections = new List[randomLlv + 1];
//
//        for (int level = 0; level <= randomLlv; level++) {
//            int levelM = randomLlv == 0 ? MAX_M_0 : MAX_M;
//            connections[level] = new ArrayList<>(levelM);
//        }
//
//        int newNodeId = nodeCount++;
//
//        Node<TItem> newNode = new Node<>(newNodeId, connections, item);
//        NODES.set(newNodeId, newNode);
//
//        Node<TItem> entryPointCopy = entryPoint;
//
//        Node<TItem> currObject = entryPointCopy;
//
//        if (currObject != null) {
//            if (newNode.maxLevel() < entryPointCopy.maxLevel()) {
//                float curDistance = euclidianDis(item.vector(), currObject.getTItem().vector);
//
//                for (int activeLevel = entryPointCopy.maxLevel(); activeLevel > newNode.maxLevel(); activeLevel--) {
//
//                }
//            }
//        }
//
//
//        if(entryPoint == null || newNode.maxLevel() > entryPointCopy.maxLevel()) {
//            this.entryPoint = newNode;
//        }
//    }
//
//
//    public int assingLevel() {
//        double unif = ThreadLocalRandom.current().nextDouble();
//        double l = -Math.log(unif) * LEVEL_LAMBDA;
//        return (int) l;
//    }
//
//    private float euclidianDis(short[] a, short[] b) {
//        float res = 0;
//
//        float d0 = ((a[0] * 1_000) - (b[0]) * 1_000);
//        res += d0 * d0;
//        float d1 = ((a[1] * 1_000) - (b[1]) * 1_000);
//        res += d1 * d1;
//        float d2 = ((a[2] * 1_000) - (b[2]) * 1_000);
//        res += d2 * d2;
//        float d3 = ((a[3] * 1_000) - (b[3]) * 1_000);
//        res += d3 * d3;
//        float d4 = ((a[4] * 1_000) - (b[4]) * 1_000);
//        res += d4 * d4;
//        float d5 = ((a[5] * 1_000) - (b[5]) * 1_000);
//        res += d5 * d5;
//        float d6 = ((a[6] * 1_000) - (b[6]) * 1_000);
//        res += d6 * d6;
//        float d7 = ((a[7] * 1_000) - (b[7]) * 1_000);
//        res += d7 * d7;
//        float d8 = ((a[8] * 1_000) - (b[8]) * 1_000);
//        res += d8 * d8;
//        float d9 = ((a[9] * 1_000) - (b[9]) * 1_000);
//        res += d9 * d9;
//        float d10 = ((a[10] * 1_000) - (b[10]) * 1_000);
//        res += d10 * d10;
//        float d11 = ((a[11] * 1_000) - (b[11]) * 1_000);
//        res += d11 * d11;
//        float d12 = ((a[12] * 1_000) - (b[12]) * 1_000);
//        res += d12 * d12;
//        float d13 = ((a[13] * 1_000) - (b[13]) * 1_000);
//        res += d13 * d13;
//
//        res = (float) Math.sqrt(res);
//
//        return res;
//    }
//
//    private class Node<TItem> {
//        private int id;
//        private List<Integer>[] connections;
//        private TItem TItem;
//
//        public Node() {
//        }
//
//        public Node(int id, List<Integer>[] connections, TItem TItem) {
//            this.id = id;
//            this.connections = connections;
//            this.TItem = TItem;
//        }
//
//        public int getId() {
//            return id;
//        }
//
//        public List<Integer>[] getConnections() {
//            return connections;
//        }
//
//        public TItem getTItem() {
//            return TItem;
//        }
//
//        public int maxLevel() {
//            return this.connections.length - 1;
//        }
//    }
//}
